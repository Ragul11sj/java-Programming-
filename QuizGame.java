// ─────────────────────────────────────────────
//  QuizGame.java  — Main class, game loop
// ─────────────────────────────────────────────

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QuizGame {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        UI.banner();
        print(UI.CYAN, "  Welcome to Brain Burst Quiz!");
        print(UI.WHITE, "  Test your knowledge across Science, History,");
        print(UI.WHITE, "  Geography, Technology and Math.\n");

        // Keep playing until user quits
        boolean playAgain = true;
        while (playAgain) {
            playGame();
            playAgain = askPlayAgain();
        }

        print(UI.MAGENTA, "\n  Thanks for playing Brain Burst! Goodbye! ⚡\n");
        scanner.close();
    }

    // ─────────────────────────────────────────────
    //  Full single game session
    // ─────────────────────────────────────────────
    private static void playGame() {

        // 1. Get player name
        System.out.print(UI.CYAN + "\n  Enter your name: " + UI.RESET);
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) name = "Player";

        // 2. Choose category
        String category = chooseCategory();

        // 3. Choose difficulty
        String difficulty = chooseDifficulty();
        int timeLimit = getTimeLimit(difficulty);

        // 4. Load questions
        List<Question> questions = QuestionBank.getQuestions(category);
        if (questions.isEmpty()) {
            print(UI.RED, "  No questions found for category: " + category);
            return;
        }

        // 5. Set up player and lifeline
        Player   player   = new Player(name);
        Lifeline lifeline = new Lifeline();

        print(UI.GREEN, "\n  Ready? Each question has " + timeLimit
                + " seconds. Good luck, " + name + "!\n");
        UI.pause(1200);

        // 6. Question loop
        List<int[]> resultLog = new ArrayList<>(); // [correct=1/0, points]

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);

            UI.clearScreen();
            UI.scoreBar(name, player.getScore(), i + 1, questions.size());

            // Show streak if active
            if (player.getStreak() >= 2) {
                print(UI.YELLOW, "  🔥 Streak x" + player.getStreak() + "!");
            }

            // Display question
            q.display(i + 1);

            // Lifeline prompt
            List<Integer> hiddenOptions = new ArrayList<>();
            if (lifeline.hasAnyLeft()) {
                System.out.print(UI.CYAN
                        + "  Use a lifeline? [L] Yes  or press Enter to skip: "
                        + UI.RESET);
                String lifeInput = scanner.nextLine().trim().toUpperCase();
                if (lifeInput.equals("L")) {
                    hiddenOptions = handleLifeline(lifeline, q, timeLimit);
                    // Re-display question with hidden options applied
                    if (!hiddenOptions.isEmpty()) {
                        displayWithHidden(q, i + 1, hiddenOptions);
                    }
                }
            }

            // Check if question was skipped via lifeline
            if (lifeline.isSkipUsed() && hiddenOptions.size() == -1) {
                player.addSkip();
                print(UI.CYAN, "  Question skipped!\n");
                UI.pause(800);
                continue;
            }

            // Start timer
            Timer timer = new Timer(timeLimit);
            timer.start();

            // Get answer
            char answer = getAnswer(timer, hiddenOptions);

            long timeTaken = timer.elapsed();

            if (answer == 'T') {
                // Time expired
                player.addWrong(timeTaken);
                UI.timeUp(q.getOptions()[q.getCorrectIndex()]);
            } else if (answer == 'S') {
                // Skipped (via lifeline mid-prompt)
                player.addSkip();
                print(UI.CYAN, "  Question skipped.");
            } else {
                int answerIndex = answer - 'A';
                if (q.isCorrect(answerIndex)) {
                    long remaining = timer.remaining();
                    int pts = ScoreCalculator.calculate(difficulty, remaining);
                    player.addCorrect(pts, timeTaken);
                    UI.correct(pts);
                    ScoreCalculator.printBreakdown(difficulty, remaining, pts);
                } else {
                    player.addWrong(timeTaken);
                    UI.wrong(q.getOptions()[q.getCorrectIndex()]);
                }
            }

            // Show explanation
            print(UI.WHITE, "  ℹ  " + q.getExplanation());
            UI.pause(1800);
        }

        // 7. Results
        showFinalResults(player, questions.size(), category, difficulty);
    }

    // ─────────────────────────────────────────────
    //  Get answer input with live timer warning
    // ─────────────────────────────────────────────
    private static char getAnswer(Timer timer, List<Integer> hidden) {
        System.out.print(UI.YELLOW + "  Your answer (A/B/C/D): " + UI.RESET);

        // Use a thread to warn when time is low
        Thread warningThread = new Thread(() -> {
            try {
                while (!timer.isExpired()) {
                    long rem = timer.remaining();
                    if (rem == 5) {
                        System.out.println(UI.RED
                                + "\n  ⚠  5 seconds remaining!" + UI.RESET);
                        System.out.print(UI.YELLOW + "  Your answer: " + UI.RESET);
                    }
                    Thread.sleep(500);
                }
            } catch (InterruptedException ignored) {}
        });
        warningThread.setDaemon(true);
        warningThread.start();

        // Read input — Java console is blocking, so we just check after input
        String input = scanner.nextLine().trim().toUpperCase();
        warningThread.interrupt();

        if (timer.isExpired()) return 'T'; // Time expired

        if (input.equals("S")) return 'S'; // Skip command

        if (input.length() == 1 && input.charAt(0) >= 'A' && input.charAt(0) <= 'D') {
            int idx = input.charAt(0) - 'A';
            // Reject if this option was hidden by 50-50
            if (hidden.contains(idx)) {
                print(UI.RED, "  [!] That option was removed by 50-50. Choose again.");
                return getAnswer(timer, hidden);
            }
            return input.charAt(0);
        }

        print(UI.RED, "  [!] Invalid input. Enter A, B, C or D.");
        return getAnswer(timer, hidden);
    }

    // ─────────────────────────────────────────────
    //  Lifeline handler — returns hidden indices
    //  Returns size -1 to signal "skip used"
    // ─────────────────────────────────────────────
    private static List<Integer> handleLifeline(Lifeline lifeline,
                                                Question q, int timeLimit) {
        lifeline.showAvailable();
        System.out.print(UI.CYAN + "  Choose [1/2/3/0]: " + UI.RESET);
        String input = scanner.nextLine().trim();

        switch (input) {
            case "1":
                if (!lifeline.isFiftyFiftyUsed()) {
                    List<Integer> removed = lifeline.useFiftyFifty(q);
                    print(UI.GREEN, "  50-50 used! Two wrong options removed.");
                    return removed;
                } else {
                    print(UI.RED, "  Already used!");
                }
                break;

            case "2":
                if (!lifeline.isSkipUsed()) {
                    lifeline.useSkip();
                    // Return special marker for skip
                    List<Integer> skipSignal = new ArrayList<>();
                    skipSignal.add(-1); // signal
                    return skipSignal;
                } else {
                    print(UI.RED, "  Already used!");
                }
                break;

            case "3":
                if (!lifeline.isExtraTimeUsed()) {
                    int bonus = lifeline.useExtraTime();
                    // We can't modify timer here — return marker with bonus
                    // Timer will be rebuilt in calling code
                    print(UI.GREEN, "  Extra Time used! +15 seconds granted.");
                    // Signal via empty list with special value
                    List<Integer> timeSignal = new ArrayList<>();
                    timeSignal.add(-2); // signal for extra time
                    return timeSignal;
                } else {
                    print(UI.RED, "  Already used!");
                }
                break;

            case "0":
                print(UI.WHITE, "  No lifeline used.");
                break;

            default:
                print(UI.RED, "  Invalid choice.");
                break;
        }
        return new ArrayList<>();
    }

    // ─────────────────────────────────────────────
    //  Re-display question hiding 50-50 options
    // ─────────────────────────────────────────────
    private static void displayWithHidden(Question q, int qNum, List<Integer> hidden) {
        System.out.println();
        print(UI.CYAN, "  Category : " + q.getCategory());
        print(UI.WHITE, "  Q" + qNum + ". " + q.getQuestionText());
        System.out.println();
        char label = 'A';
        String[] opts = q.getOptions();
        for (int i = 0; i < opts.length; i++) {
            if (hidden.contains(i)) {
                System.out.println(UI.RED + "     [" + label + "] ——————" + UI.RESET);
            } else {
                System.out.println("     [" + label + "] " + opts[i]);
            }
            label++;
        }
        System.out.println();
    }

    // ─────────────────────────────────────────────
    //  Category selection menu
    // ─────────────────────────────────────────────
    private static String chooseCategory() {
        System.out.println();
        print(UI.CYAN, "  Choose a Category:");
        print(UI.WHITE, "    [1] All Mixed");
        print(UI.WHITE, "    [2] Science");
        print(UI.WHITE, "    [3] History");
        print(UI.WHITE, "    [4] Geography");
        print(UI.WHITE, "    [5] Technology");
        print(UI.WHITE, "    [6] Math");
        System.out.print(UI.YELLOW + "\n  Enter choice (1-6): " + UI.RESET);
        String input = scanner.nextLine().trim();
        switch (input) {
            case "2": return "Science";
            case "3": return "History";
            case "4": return "Geography";
            case "5": return "Technology";
            case "6": return "Math";
            default:  return "all";
        }
    }

    // ─────────────────────────────────────────────
    //  Difficulty selection menu
    // ─────────────────────────────────────────────
    private static String chooseDifficulty() {
        System.out.println();
        print(UI.CYAN, "  Choose Difficulty:");
        print(UI.GREEN,  "    [1] Easy    (20s per Q, 8 base pts)");
        print(UI.YELLOW, "    [2] Medium  (15s per Q, 12 base pts)");
        print(UI.RED,    "    [3] Hard    (10s per Q, 18 base pts)");
        System.out.print(UI.YELLOW + "\n  Enter choice (1-3): " + UI.RESET);
        String input = scanner.nextLine().trim();
        switch (input) {
            case "2": return "medium";
            case "3": return "hard";
            default:  return "easy";
        }
    }

    // ─────────────────────────────────────────────
    //  Returns time limit in seconds by difficulty
    // ─────────────────────────────────────────────
    private static int getTimeLimit(String difficulty) {
        switch (difficulty) {
            case "medium": return 15;
            case "hard":   return 10;
            default:       return 20;
        }
    }

    // ─────────────────────────────────────────────
    //  Final results screen
    // ─────────────────────────────────────────────
    private static void showFinalResults(Player player, int total,
                                          String category, String difficulty) {
        UI.clearScreen();
        UI.banner();
        print(UI.MAGENTA, "  ════════════ FINAL RESULTS ════════════");
        System.out.println();
        player.printStats(total);
        System.out.println();
        UI.divider();
        double pct = player.getAccuracy(total);
        UI.showGrade(pct);
        UI.divider();
        System.out.println();
    }

    // ─────────────────────────────────────────────
    //  Play again prompt
    // ─────────────────────────────────────────────
    private static boolean askPlayAgain() {
        System.out.print(UI.CYAN + "  Play again? [Y/N]: " + UI.RESET);
        String input = scanner.nextLine().trim().toUpperCase();
        return input.equals("Y");
    }

    // Shortcut print helper
    private static void print(String color, String text) {
        System.out.println(color + text + UI.RESET);
    }
}

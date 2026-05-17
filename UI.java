// ─────────────────────────────────────────────
//  UI.java  — Terminal display helpers
// ─────────────────────────────────────────────

public class UI {

    // Colours (ANSI escape codes)
    public static final String RESET   = "\u001B[0m";
    public static final String BOLD    = "\u001B[1m";
    public static final String GREEN   = "\u001B[32m";
    public static final String RED     = "\u001B[31m";
    public static final String YELLOW  = "\u001B[33m";
    public static final String CYAN    = "\u001B[36m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String BLUE    = "\u001B[34m";
    public static final String WHITE   = "\u001B[37m";

    // Print a coloured line
    public static void print(String color, String text) {
        System.out.println(color + text + RESET);
    }

    // Print divider line
    public static void divider() {
        print(CYAN, "  " + "─".repeat(52));
    }

    // Clear screen (works on most terminals)
    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    // Print the game banner
    public static void banner() {
        clearScreen();
        System.out.println();
        print(CYAN,    "  ╔══════════════════════════════════════════════╗");
        print(CYAN,    "  ║                                              ║");
        print(MAGENTA, "  ║       ⚡  BRAIN BURST QUIZ GAME  ⚡          ║");
        print(CYAN,    "  ║                                              ║");
        print(CYAN,    "  ╚══════════════════════════════════════════════╝");
        System.out.println();
    }

    // Print correct feedback
    public static void correct(int points) {
        System.out.println();
        print(GREEN, "  ✔  CORRECT!  +" + points + " pts");
    }

    // Print wrong feedback
    public static void wrong(String correctAnswer) {
        System.out.println();
        print(RED, "  ✘  WRONG!  Correct answer: " + correctAnswer);
    }

    // Print time expired
    public static void timeUp(String correctAnswer) {
        System.out.println();
        print(YELLOW, "  ⏰  TIME'S UP!  Correct answer: " + correctAnswer);
    }

    // Print current score bar
    public static void scoreBar(String playerName, int score, int qNum, int total) {
        System.out.println();
        print(CYAN, "  Player: " + playerName
                + "   |   Score: " + score + " pts"
                + "   |   Q" + qNum + "/" + total);
        divider();
    }

    // Show result grade based on percentage
    public static void showGrade(double pct) {
        System.out.println();
        if (pct >= 90) {
            print(YELLOW,  "  🏆  BRILLIANT! Outstanding performance!");
        } else if (pct >= 70) {
            print(GREEN,   "  🌟  GREAT JOB! Well done!");
        } else if (pct >= 50) {
            print(CYAN,    "  👍  NOT BAD! Keep practicing!");
        } else {
            print(RED,     "  📚  KEEP STUDYING! You'll do better next time!");
        }
    }

    // Pause and wait (simulate brief delay between questions)
    public static void pause(int millis) {
        try { Thread.sleep(millis); } catch (InterruptedException ignored) {}
    }
}

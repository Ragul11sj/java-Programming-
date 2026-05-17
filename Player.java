// ─────────────────────────────────────────────
//  Player.java  — Tracks player score and stats
// ─────────────────────────────────────────────

public class Player {

    private String name;
    private int    score;
    private int    correctAnswers;
    private int    wrongAnswers;
    private int    skipped;
    private int    streak;
    private int    bestStreak;
    private long   totalTimeTaken; // in seconds

    // Constructor
    public Player(String name) {
        this.name          = name;
        this.score         = 0;
        this.correctAnswers = 0;
        this.wrongAnswers  = 0;
        this.skipped       = 0;
        this.streak        = 0;
        this.bestStreak    = 0;
        this.totalTimeTaken = 0;
    }

    // Called when player answers correctly
    public void addCorrect(int points, long timeTaken) {
        this.score += points;
        this.correctAnswers++;
        this.streak++;
        this.totalTimeTaken += timeTaken;
        if (streak > bestStreak) bestStreak = streak;
    }

    // Called when player answers wrongly
    public void addWrong(long timeTaken) {
        this.wrongAnswers++;
        this.streak = 0;
        this.totalTimeTaken += timeTaken;
    }

    // Called when player skips
    public void addSkip() {
        this.skipped++;
        this.streak = 0;
    }

    // Getters
    public String getName()          { return name;           }
    public int    getScore()         { return score;          }
    public int    getCorrectAnswers(){ return correctAnswers; }
    public int    getWrongAnswers()  { return wrongAnswers;   }
    public int    getSkipped()       { return skipped;        }
    public int    getBestStreak()    { return bestStreak;     }
    public int    getStreak()        { return streak;         }

    public double getAccuracy(int total) {
        if (total == 0) return 0;
        return (correctAnswers * 100.0) / total;
    }

    public long getAvgTime(int answered) {
        if (answered == 0) return 0;
        return totalTimeTaken / answered;
    }

    // Print final stats
    public void printStats(int totalQuestions) {
        int answered = correctAnswers + wrongAnswers;
        System.out.println();
        System.out.println("  Player   : " + name);
        System.out.println("  Score    : " + score + " pts");
        System.out.printf ("  Accuracy : %.1f%%%n", getAccuracy(totalQuestions));
        System.out.println("  Correct  : " + correctAnswers + " / " + totalQuestions);
        System.out.println("  Wrong    : " + wrongAnswers);
        System.out.println("  Skipped  : " + skipped);
        System.out.println("  Best Streak : " + bestStreak);
        System.out.println("  Avg Time : " + getAvgTime(answered) + "s per question");
    }
}

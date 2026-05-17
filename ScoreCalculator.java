// ─────────────────────────────────────────────
//  ScoreCalculator.java  — Points per answer
// ─────────────────────────────────────────────

public class ScoreCalculator {

    // Base points per difficulty
    public static final int EASY_BASE   = 8;
    public static final int MEDIUM_BASE = 12;
    public static final int HARD_BASE   = 18;

    // Time bonus multiplier — faster answers earn more
    // speedBonus = remaining seconds * multiplier
    public static final double SPEED_MULTIPLIER = 0.5;

    // Calculate score for a correct answer
    public static int calculate(String difficulty, long secondsRemaining) {
        int base;
        switch (difficulty.toLowerCase()) {
            case "medium": base = MEDIUM_BASE; break;
            case "hard":   base = HARD_BASE;   break;
            default:       base = EASY_BASE;   break;
        }
        int speedBonus = (int)(secondsRemaining * SPEED_MULTIPLIER);
        return base + speedBonus;
    }

    // Print a breakdown of how points were earned
    public static void printBreakdown(String difficulty, long secondsRemaining, int total) {
        int base;
        switch (difficulty.toLowerCase()) {
            case "medium": base = MEDIUM_BASE; break;
            case "hard":   base = HARD_BASE;   break;
            default:       base = EASY_BASE;   break;
        }
        int speedBonus = (int)(secondsRemaining * SPEED_MULTIPLIER);
        System.out.println("  Points: " + base + " (base) + " + speedBonus
                + " (speed bonus) = +" + total + " pts");
    }
}

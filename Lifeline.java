// ─────────────────────────────────────────────
//  Lifeline.java  — Manages the 3 lifelines
// ─────────────────────────────────────────────

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Lifeline {

    private boolean fiftyFiftyUsed;
    private boolean skipUsed;
    private boolean extraTimeUsed;

    public Lifeline() {
        fiftyFiftyUsed = false;
        skipUsed       = false;
        extraTimeUsed  = false;
    }

    // Show which lifelines are still available
    public void showAvailable() {
        System.out.println("  Available Lifelines:");
        if (!fiftyFiftyUsed)  System.out.println("    [1] 50-50       (removes 2 wrong options)");
        if (!skipUsed)        System.out.println("    [2] Skip        (skip this question)");
        if (!extraTimeUsed)   System.out.println("    [3] Extra Time  (+15 seconds)");
        if (fiftyFiftyUsed && skipUsed && extraTimeUsed)
            System.out.println("    All lifelines used!");
        System.out.println("    [0] Cancel (don't use any)");
    }

    public boolean hasAnyLeft() {
        return !fiftyFiftyUsed || !skipUsed || !extraTimeUsed;
    }

    // ── 50-50: returns list of indices to HIDE ──
    public List<Integer> useFiftyFifty(Question q) {
        if (fiftyFiftyUsed) {
            System.out.println("  [!] 50-50 already used!");
            return new ArrayList<>();
        }
        fiftyFiftyUsed = true;
        List<Integer> toRemove = new ArrayList<>();
        Random rand = new Random();

        // Collect wrong option indices
        List<Integer> wrongIndices = new ArrayList<>();
        for (int i = 0; i < q.getOptions().length; i++) {
            if (i != q.getCorrectIndex()) wrongIndices.add(i);
        }

        // Shuffle and pick 2 to remove
        java.util.Collections.shuffle(wrongIndices);
        toRemove.add(wrongIndices.get(0));
        toRemove.add(wrongIndices.get(1));
        return toRemove;
    }

    // ── Skip: returns true if skip allowed ──
    public boolean useSkip() {
        if (skipUsed) {
            System.out.println("  [!] Skip already used!");
            return false;
        }
        skipUsed = true;
        return true;
    }

    // ── Extra Time: returns bonus seconds ──
    public int useExtraTime() {
        if (extraTimeUsed) {
            System.out.println("  [!] Extra Time already used!");
            return 0;
        }
        extraTimeUsed = true;
        return 15;
    }

    // Getters
    public boolean isFiftyFiftyUsed() { return fiftyFiftyUsed; }
    public boolean isSkipUsed()       { return skipUsed;       }
    public boolean isExtraTimeUsed()  { return extraTimeUsed;  }
}

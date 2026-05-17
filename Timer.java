// ─────────────────────────────────────────────
//  Timer.java  — Countdown timer per question
// ─────────────────────────────────────────────

public class Timer {

    private int timeLimit;   // seconds allowed
    private long startTime;  // System.currentTimeMillis() at start

    public Timer(int timeLimit) {
        this.timeLimit = timeLimit;
    }

    // Start the timer
    public void start() {
        this.startTime = System.currentTimeMillis();
    }

    // Add bonus seconds (from Extra Time lifeline)
    public void addTime(int seconds) {
        this.timeLimit += seconds;
        System.out.println("  [+] " + seconds + " seconds added! New limit: " + timeLimit + "s");
    }

    // How many seconds have elapsed since start()
    public long elapsed() {
        return (System.currentTimeMillis() - startTime) / 1000;
    }

    // How many seconds are left
    public long remaining() {
        long rem = timeLimit - elapsed();
        return Math.max(rem, 0);
    }

    // Has the time run out?
    public boolean isExpired() {
        return elapsed() >= timeLimit;
    }

    public int getTimeLimit() { return timeLimit; }
}

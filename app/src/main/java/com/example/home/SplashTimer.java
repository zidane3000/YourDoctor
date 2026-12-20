package com.example.home;

/** Counts foreground time only. All timestamps use the same monotonic clock. */
final class SplashTimer {
    static final long DURATION_MS = 3000L;

    private long remainingMs;
    private long resumedAt;
    private boolean running;
    private boolean finished;

    SplashTimer(long remainingMs) {
        this.remainingMs = Math.max(0L, Math.min(DURATION_MS, remainingMs));
    }

    long resume(long nowMs) {
        if (running || finished) return -1L;
        running = true;
        resumedAt = nowMs;
        return remainingMs;
    }

    long remaining(long nowMs) {
        if (!running) return remainingMs;
        long elapsed = Math.max(0L, nowMs - resumedAt);
        return Math.max(0L, remainingMs - elapsed);
    }

    void pause(long nowMs) {
        remainingMs = remaining(nowMs);
        running = false;
    }

    boolean finishIfDue(long nowMs) {
        if (!running || remaining(nowMs) > 0L) return false;
        pause(nowMs);
        finished = true;
        return true;
    }

    boolean isFinished() {
        return finished;
    }
}

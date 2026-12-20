package com.example.home;

import org.junit.Test;

import static org.junit.Assert.*;

// Explicit monotonic timestamps avoid sleeps and Android framework dependencies.
public class SplashTimerTest {
    private final SplashTimer timer = new SplashTimer(SplashTimer.DURATION_MS);

    @Test public void opensOnceAtThreeSecondsDespiteDuplicateResumeAndCallback() {
        assertFalse(timer.finishIfDue(100));
        assertEquals(3000L, timer.resume(100));
        assertEquals(-1L, timer.resume(900));
        assertFalse(timer.finishIfDue(3099));
        assertFalse(timer.isFinished());
        assertTrue(timer.finishIfDue(3100));
        assertTrue(timer.isFinished());
        assertFalse(timer.finishIfDue(3100));
        timer.pause(3200);
        assertEquals(-1L, timer.resume(3300));
        assertFalse(timer.finishIfDue(7000));
    }

    @Test public void onlyForegroundTimeCountsAcrossSeveralPauses() {
        timer.resume(1000);
        timer.pause(1700);
        timer.pause(2000);
        assertFalse(timer.finishIfDue(4000));
        assertEquals(2300L, timer.remaining(30000));
        assertEquals(2300L, timer.resume(30000));
        timer.pause(31200);
        assertFalse(timer.finishIfDue(32300));
        assertEquals(1100L, timer.resume(50000));
        assertFalse(timer.finishIfDue(51099));
        assertTrue(timer.finishIfDue(51100));
    }

    @Test public void overdueCallbackWhilePausedMustWaitForForeground() {
        timer.resume(100);
        timer.pause(3200);
        assertEquals(0L, timer.remaining(3200));
        assertFalse(timer.finishIfDue(3300));
        assertEquals(0L, timer.resume(6000));
        assertTrue(timer.finishIfDue(6000));
        assertFalse(timer.finishIfDue(6001));
    }

    @Test public void recreatedScreenContinuesCountdownAndOldCallbackIsHarmless() {
        timer.resume(100);
        long saved = timer.remaining(1300);
        assertEquals(1800L, saved);
        timer.pause(1300);
        SplashTimer recreated = new SplashTimer(saved);
        assertEquals(1800L, recreated.resume(2000));
        assertFalse(timer.finishIfDue(3100));
        assertFalse(recreated.finishIfDue(3799));
        assertTrue(recreated.finishIfDue(3800));
        assertFalse(timer.finishIfDue(4000));
    }

    @Test public void destructionAfterPauseCannotTriggerPendingCallback() {
        timer.resume(10);
        timer.pause(200);
        timer.pause(300);
        assertFalse(timer.finishIfDue(3010));
        assertFalse(timer.isFinished());
        assertEquals(2810L, timer.remaining(5000));
    }

    @Test public void snapshotDoesNotRestartOrPauseCountdown() {
        timer.resume(0);
        assertEquals(2700L, timer.remaining(300));
        assertEquals(2000L, timer.remaining(1000));
        assertTrue(timer.finishIfDue(3200));
    }
}

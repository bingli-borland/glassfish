/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * bing.li                            2026-07-17                              Initial version
 *
 */


package com.sun.enterprise.server.logging;

import java.util.Timer;

public class LogRotationTimer {
    private Timer rotationTimer;

    private LogRotationTimerTask rotationTimerTask;

    private static LogRotationTimer instance = new LogRotationTimer();

    private LogRotationTimer() {
        rotationTimer = new Timer("log-rotation-timer");
    }

    public static LogRotationTimer getInstance() {
        return instance;
    }

    public void startTimer(LogRotationTimerTask timerTask) {
        rotationTimerTask = timerTask;
        rotationTimer.schedule(rotationTimerTask,
                timerTask.getRotationTimerValue());
    }

    public void stopTimer() {
        rotationTimer.cancel();
    }

    public void restartTimer() {
        // We will restart the timer only if the timerTask is set which
        // means user has set a value for LogRotation based on Time
        if (rotationTimerTask != null) {
            rotationTimerTask.cancel();
            rotationTimerTask = new LogRotationTimerTask(
                    // This is wierd, We need to have a fresh TimerTask object
                    // to reschedule the work.
                    rotationTimerTask.task,
                    rotationTimerTask.getRotationTimerValueInMinutes());
            rotationTimer.schedule(rotationTimerTask,
                    rotationTimerTask.getRotationTimerValue());
        }
    }

    public void restartTimerForDayBasedRotation() {
        // We will restart the timer only if the timerTask is set which
        // means user has set a value for LogRotation based on Time
        if (rotationTimerTask != null) {
            rotationTimerTask.cancel();
            rotationTimerTask = new LogRotationTimerTask(
                    // This is wierd, We need to have a fresh TimerTask object
                    // to reschedule the work.
                    rotationTimerTask.task,
                    60 * 24);
            rotationTimer.schedule(rotationTimerTask,
                    1000 * 60 * 60 * 24);
        }
    }

}

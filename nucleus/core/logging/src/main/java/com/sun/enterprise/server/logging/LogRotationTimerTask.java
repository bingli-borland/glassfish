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


import com.astra.enterprise.api.logging.Task;
import java.util.TimerTask;

public class LogRotationTimerTask extends TimerTask {
    private long timerValue;
    Task task;


    public LogRotationTimerTask(Task task, long timeInMinutes ) {
        timerValue = timeInMinutes * 60 * 1000;
        this.task = task;
    }

    public long getRotationTimerValue( ) {
        return timerValue;
    }

    public long getRotationTimerValueInMinutes( ) {
        // We are just converting the value from milliseconds back to 
        // minutes
        return timerValue/60000;
    }

    public void run( ) {
        task.run();
    }
}    


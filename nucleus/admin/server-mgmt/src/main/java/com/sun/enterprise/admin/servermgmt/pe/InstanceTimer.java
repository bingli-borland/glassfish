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


package com.sun.enterprise.admin.servermgmt.pe;

public final class InstanceTimer implements Runnable
{
    private final   int             timeOutSeconds;
    private final   TimerCallback   callBack;
    private final   int             startAfterSeconds;
    private boolean                 timeOutReached;
    private long                    startTime;

    public InstanceTimer(int timeOutSeconds,
                  int startAfterSeconds,
                  TimerCallback callBack)
    {
        this.timeOutSeconds     = timeOutSeconds;
        this.startAfterSeconds  = startAfterSeconds;
        this.callBack           = callBack;
        this.timeOutReached     = false;
    }

    public void run()
    {
        startTime = System.currentTimeMillis();
        try
        {
            Thread.sleep(startAfterSeconds * 1000L);
            while (!timeOutReached() && !callBack.check())
            {
                try
                {
                    Thread.sleep(1000);
                    computeTimeOut();
                }
                catch (InterruptedException ie)
                {
                    //sLogger.warning(ie.toString());
                    timeOutReached = true;
                }
            }
        }
        catch (Exception e)
        {
            //sLogger.warning(e.toString());
            timeOutReached = true;
        }
    }

    private boolean timeOutReached()
    {
        return timeOutReached;
    }

    private void computeTimeOut()
    {
        long currentTime = System.currentTimeMillis();
        timeOutReached =
            ((currentTime - startTime) >= (timeOutSeconds * 1000L));
    }
}

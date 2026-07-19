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


package com.astra.enterprise.admin.amx.util;

/**
Central registry of timing values. Not intended for threaded use.
 */
public final class TimingDelta
{
    private long mLastNanos;

    public TimingDelta()
    {
        mLastNanos = System.nanoTime();
    }

    /**
    @deprecated use elapsedNanos
     */
    public long elapsed()
    {
        return elapsedNanos();
    }

    public long elapsedNanos()
    {
        final long now = System.nanoTime();
        final long elapsed = now - mLastNanos;
        mLastNanos = now;
        return elapsed;
    }

    public long elapsedMicros()
    {
        return elapsed() / 1000;
    }

    public long elapsedMillis()
    {
        return elapsed() / (1000 * 1000);
    }

}


































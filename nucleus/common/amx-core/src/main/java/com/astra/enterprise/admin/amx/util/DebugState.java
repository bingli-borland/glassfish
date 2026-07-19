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
 */
public interface DebugState
{
    /**
    Convenience class when a simple implement is desired.
     */
    public static final class Impl implements DebugState
    {
        private final boolean mStatus;

        public Impl(boolean status)
        {
            mStatus = status;
        }

        public boolean getDebug()
        {
            return (mStatus);
        }

    }

    /**
    Return true if debugging is on.
     */
    public boolean getDebug();

}



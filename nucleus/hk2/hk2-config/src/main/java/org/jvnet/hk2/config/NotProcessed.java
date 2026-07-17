/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package org.jvnet.hk2.config;

/**
 * An explanation of a change could not be processed.
 * Generally, 'null' means a change was processed, so create this class only
 * if a change could not be processed.
 *
 * @author Lloyd Chambers
 */
public final class NotProcessed {
    private final String mReason;
    public NotProcessed( final String reason ) {
        mReason = reason == null ?  "unspecified" : reason;
    }
    public String getReason() { return mReason; }
}

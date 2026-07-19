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


package com.astra.enterprise.flashlight.provider;

/**
 * @author Mahesh Kannan
 *         Date: May 29, 2008
 */
public class ProbeProviderException
    extends RuntimeException {

    public ProbeProviderException(String msg) {
            super(msg);
    }

    public ProbeProviderException(String msg, Throwable th) {
            super(msg, th);
    }            

}

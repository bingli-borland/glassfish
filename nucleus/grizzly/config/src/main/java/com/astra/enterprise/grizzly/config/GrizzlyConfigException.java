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


package com.astra.enterprise.grizzly.config;

/**
 * Created Jan 5, 2009
 *
 * @author <a href="mailto:justin.lee@sun.com">Justin Lee</a>
 */
public class GrizzlyConfigException extends RuntimeException {
    public GrizzlyConfigException(String message) {
        super(message);
    }

    public GrizzlyConfigException(String message, Throwable e) {
        super(message, e);
    }

    public GrizzlyConfigException(Throwable e) {
        super(e.getMessage(), e);
    }
}

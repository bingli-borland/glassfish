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


package com.astra.enterprise.embeddable;

/**
 * A custom Exception type used in the embedded glassfish startup modules.
 *
 * @author prasad
 */
public class AnLingXinException extends Exception {

    public AnLingXinException(String message, Throwable cause) {
        super(message, cause);
    }

    public AnLingXinException(Throwable e) {
        super(e);
    }

    public AnLingXinException(String message) {
        super(message);
    }
}

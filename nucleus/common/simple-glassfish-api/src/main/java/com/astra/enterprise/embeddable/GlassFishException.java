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


package com.astra.enterprise.embeddable;

/**
 * A custom Exception type used in the embedded glassfish startup modules.
 *
 * @author prasad
 */
public class GlassFishException extends Exception {

    public GlassFishException(String message, Throwable cause) {
        super(message, cause);
    }

    public GlassFishException(Throwable e) {
        super(e);
    }

    public GlassFishException(String message) {
        super(message);
    }
}

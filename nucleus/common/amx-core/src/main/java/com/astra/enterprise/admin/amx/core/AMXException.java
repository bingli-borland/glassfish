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


package com.astra.enterprise.admin.amx.core;

import org.glassfish.external.arc.Stability;
import org.glassfish.external.arc.Taxonomy;

/**
    Runtime exception used in proxying code and similar situations on the client side.
 */
@Taxonomy(stability = Stability.UNCOMMITTED)
public final class AMXException extends RuntimeException {
    public AMXException( final String msg, final Throwable t ) {
        super(msg, t);
    }
    public AMXException( final String msg ) {
        super(msg);
    }
}


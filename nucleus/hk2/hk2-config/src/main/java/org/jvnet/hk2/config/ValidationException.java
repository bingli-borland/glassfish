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


package org.jvnet.hk2.config;

import org.glassfish.hk2.api.HK2Exception;

/**
 *
 * @author &#2325;&#2375;&#2342;&#2366;&#2352 (km@dev.java.net)
 * @since hk2 0.3.10
 */
public class ValidationException extends HK2Exception {

    /**
     * For serialization
     */
    private static final long serialVersionUID = -5128377821321122996L;
    
    public ValidationException() {
        super();
    }
    public ValidationException(String msg) {
        super(msg);
    }
    public ValidationException(Throwable e) {
        super(e);
    }
}

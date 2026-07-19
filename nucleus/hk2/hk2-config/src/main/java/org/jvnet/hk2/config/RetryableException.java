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
 * RetryableException indicates that an operation failed to execute property but
 * could be successful in a later attempt
 * 
 * @author Jerome Dochez
 */
public class RetryableException extends HK2Exception {

    /**
     * For serialization
     */
    private static final long serialVersionUID = -3005924251956145774L;
    
}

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


package com.oracle.cdi.cases.devtests.predestroy.lib;

/**
 * @author jwells
 *
 */
public class PreDestroyConstants {
    public static final String CREATED = "created ";
    public static final String PRODUCER_PRE_DESTROY_IN = "calling request bean from preDestroy";
    public static final String EXPECTED_EXCEPTION = "request bean properly threw ContextNotActiveException";
    public static final String IN_REQUEST_METHOD = "beanMethod called";

}

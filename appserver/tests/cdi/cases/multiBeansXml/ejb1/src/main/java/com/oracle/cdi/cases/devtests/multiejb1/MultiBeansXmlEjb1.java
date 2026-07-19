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


package com.oracle.cdi.cases.devtests.multiejb1;

import java.util.List;

/**
 * @author jwells
 *
 */
public interface MultiBeansXmlEjb1 {
    public final static String INTERCEPTOR1 = "Interceptor1";
    public final static String CALL_ME1 = "CallMe1";
    
    /**
     * This method should have all interceptors listed in the return list
     * 
     * @param callerList An empty, non-null list
     * @return The list of all the classes that intercepted (and the final impl class) this call
     */
    public List<String> callMe(List<String> callerList);

}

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


package com.astra.enterprise.common.locator;

import javax.inject.Inject;

/**
 * @author jwells
 *
 */
public class SimpleInjectee {
    @Inject
    private SimpleService simpleService;
    
    /**
     * Used by the test code to ensure we can call a proxied service
     * from a PerLookup object
     */
    public void callIt() {
        simpleService.callMe();
    }

}

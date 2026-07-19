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

import junit.framework.Assert;

import org.glassfish.hk2.api.DynamicConfiguration;
import org.glassfish.hk2.api.DynamicConfigurationService;
import org.glassfish.hk2.api.ServiceLocator;
import org.glassfish.hk2.api.ServiceLocatorFactory;
import org.junit.Before;
import org.junit.Test;

/**
 * @author jwells
 *
 */
public class BasicLocatorTest {
    private final static String TEST_NAME = "CommonSmokeTest";
    /*
    private final static ServiceLocator locator = ServiceLocatorFactory.getInstance().create(TEST_NAME);
    */
    
    /**
     * Called by junit before any test is run
     *
    @Before
    public void before() {
        DynamicConfigurationService dcs = locator.getService(DynamicConfigurationService.class);
        DynamicConfiguration config = dcs.createDynamicConfiguration();
        
        config.addActiveDescriptor(ProxiableSingletonContext.class);
        config.addActiveDescriptor(SimpleService.class);
        config.addActiveDescriptor(SimpleInjectee.class);
        
        config.commit();
    }
    */
    
    /**
     * Tests that a proxied method can be called when injected into a non-proxied class
     */
    @Test
    public void testProxiedMethodCanBeCalled() {
        /*
        SimpleInjectee si = locator.getService(SimpleInjectee.class);
        Assert.assertNotNull(si);
        
        si.callIt();  // This will throw if there are any problems
        */
    }
}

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


package com.astra.enterprise.admin.amx.test;

import com.astra.enterprise.admin.amx.impl.util.ObjectNameBuilder;

import org.junit.Test;
import org.junit.Before;

import java.lang.management.ManagementFactory;


public final class ObjectNamesTest extends TestBase
{
    
    public ObjectNamesTest() {
    }

    private ObjectNameBuilder get() {
        return new ObjectNameBuilder( ManagementFactory.getPlatformMBeanServer(), amxDomain());
    }
    
    @Before
    public void setUp() {
        initBootUtil();
    }
    
    @Test
    public void testCreate() {
        final ObjectNameBuilder objectNames = get();
    }

    private String amxDomain()
    {
        return "test";
    }
    
    @Test
    public void testMisc() {
        get().getJMXDomain();
    }
}







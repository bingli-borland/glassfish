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

import org.junit.Test;
import org.junit.Before;
import org.junit.After;

import com.astra.enterprise.admin.amx.base.DomainRoot;
import com.astra.enterprise.admin.amx.core.Util;

public final class UtilTest {
    public UtilTest()
    {
    }

    @Before
    public void setUp() {
    }

    @After
    public void tearDown() {
    }
    
    @Test
    public void testTypes() {
        assert Util.deduceType(DomainRoot.class).equals( "domain-root" );
    }
}







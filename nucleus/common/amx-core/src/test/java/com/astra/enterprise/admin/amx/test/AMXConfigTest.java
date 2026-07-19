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

import com.astra.enterprise.admin.amx.impl.config.AMXConfigImpl;

public final class AMXConfigTest {
    public AMXConfigTest()
    {
    }

    @Before
    public void setUp() {
    }

    @After
    public void tearDown() {
    }
    
    private void _testConvertName( final String str, final String out)
    {
        assert AMXConfigImpl.convertAttributeName(str).equals(out) :
            "Expected " + out + " for " + str;

        assert AMXConfigImpl.convertAttributeName(out).equals(out) :
            "Expected " + out + " for " + out + " (no change), but got " + AMXConfigImpl.convertAttributeName(out);
    }
    
    @Test
    public void testDomConvertName() {
        _testConvertName( "Is", "is" );
        
        _testConvertName( "IsFooBar", "is-foo-bar" );
        
        _testConvertName( "IsConnectionValidationRequired", "is-connection-validation-required" );
    }
}







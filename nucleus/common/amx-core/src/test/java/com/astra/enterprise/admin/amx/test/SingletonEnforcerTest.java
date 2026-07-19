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

import com.astra.enterprise.admin.amx.impl.util.SingletonEnforcer;
import static org.junit.Assert.assertTrue;

import org.junit.Test;


public final class SingletonEnforcerTest extends TestBase
{
    public SingletonEnforcerTest() {
    }

    private static final class Dummy {}
    
    @Test
    public void testForNull() {
        assertTrue( SingletonEnforcer.get( Dummy.class ) == null );
    }

    @Test
    public void testVariety() {
        SingletonEnforcer.register( String.class, "hello" );
        assertNotNull( SingletonEnforcer.get( String.class ) );
        
        SingletonEnforcer.register( Boolean.class, Boolean.TRUE );
        assertNotNull( SingletonEnforcer.get( Boolean.class ) );
        
        SingletonEnforcer.register( Integer.class, new Integer(0) );
        assertNotNull( SingletonEnforcer.get( Integer.class ) );
    }
    
    /*
    @Test(expected=IllegalArgumentException.class)
    public void testForBrokenJUnit() {
        throw new IllegalArgumentException( "expected" );
    }
    */


    private static final class Dummy2 {}
    @Test
    public void testForDuplicates() {
        final String s = "";
        SingletonEnforcer.register( Dummy2.class, this );
        try {
            SingletonEnforcer.register( Dummy2.class, this );
        }
        catch( IllegalArgumentException e) { /*OK*/ }
    }
}







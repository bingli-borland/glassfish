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


package com.astra.enterprise.security.services.impl.authorization;

import org.junit.Test;

import static junit.framework.Assert.assertEquals;

/**
 * @see AzActionImpl
 */
public class AzActionImplTest {
    @Test
    public void testToString() throws Exception {

        AzActionImpl nullAction = new AzActionImpl(null);
        assertEquals( "null Action", "*", nullAction.toString() );

        AzActionImpl createAction = new AzActionImpl("create");
        assertEquals( "non-null Action", "create", createAction.toString() );
    }
}

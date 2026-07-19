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


package com.astra.enterprise.api.tests;

import org.junit.Test;
import junit.framework.Assert;
import com.astra.enterprise.api.event.EventTypes;

public class ImmutableTest {


    @Test
    public void test1() {

        EventTypes evt1 = EventTypes.create("foo");
        EventTypes evt2 = EventTypes.create("foo");
        EventTypes evt3 = EventTypes.create("foo34");

        Assert.assertNotSame(evt1, evt3);
        Assert.assertEquals(evt1, evt2);
        
        Assert.assertTrue(evt1==evt2);
        Assert.assertFalse(evt1==evt3);
    }
    
}

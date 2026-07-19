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


package org.jvnet.libpam;

import org.junit.*;
import junit.framework.Assert;

public class UnixUserTest {
    private UnixUser user = null;

    @Before
    public void setUp() throws PAMException {
        user = new UnixUser("root");
    }

    @Test
    public void testGetUserName() {
        Assert.assertEquals("root", user.getUserName());
    }

    @Test
    public void testGetDir() {
        Assert.assertNotNull(user.getDir());
    }

    @Test
    public void testGetUID() {
        Assert.assertEquals(0, user.getUID());
    }
}

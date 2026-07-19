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


package com.sun.enterprise.security.perms;


import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import java.security.AllPermission;
import java.security.Permission;
import java.io.FilePermission;

import junit.framework.Assert;

public class VoidPermissionTest {

    @BeforeClass
    public static void setUpBeforeClass() throws Exception {
    }

    @AfterClass
    public static void tearDownAfterClass() throws Exception {
    }

    
    @Test
    public void testImpliedByAllPermission() {
        
        Permission allPerm = new AllPermission();
        
        VoidPermission vPerm = new VoidPermission();
        
        
        Assert.assertTrue(allPerm.implies(vPerm));
        
        Assert.assertTrue(!vPerm.implies(allPerm));
    }
    
    
    @Test
    public void testNotImplied() {
        
        VoidPermission vPerm = new VoidPermission();
        FilePermission fPerm = new FilePermission("/scratch/test/*", "read");
        
        Assert.assertTrue(!vPerm.implies(fPerm));
        Assert.assertTrue(!fPerm.implies(vPerm));
    }

    
    @Test
    public void testNoImplySelf() {
        VoidPermission vPerm1 = new VoidPermission();
        VoidPermission vPerm2 = new VoidPermission();
        
        Assert.assertTrue(!vPerm1.implies(vPerm2));
        Assert.assertTrue(!vPerm2.implies(vPerm1));
        
        Assert.assertTrue(!vPerm1.implies(vPerm1));
    }
}

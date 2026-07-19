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


package com.astra.enterprise.weld;

import org.junit.Test;

import static junit.framework.Assert.assertEquals;

/**
 * @author <a href="mailto:j.j.snyder@oracle.com">JJ Snyder</a>
 */
public class WeldContainerTest {
    @Test
    public void testgetDeployer() throws Exception {
        WeldContainer weldContainer = new WeldContainer();
        assertEquals( WeldDeployer.class, weldContainer.getDeployer() );
    }

    @Test
    public void testgetName() throws Exception {
        WeldContainer weldContainer = new WeldContainer();
        assertEquals( "Weld", weldContainer.getName() );
    }
}

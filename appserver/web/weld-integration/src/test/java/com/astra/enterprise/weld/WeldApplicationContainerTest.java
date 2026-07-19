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

import com.astra.enterprise.api.deployment.ApplicationContext;
import org.junit.Test;
import static junit.framework.Assert.*;

/**
 * @author <a href="mailto:j.j.snyder@oracle.com">JJ Snyder</a>
 */
public class WeldApplicationContainerTest {
    @Test
    public void testAll() throws Exception {
        WeldApplicationContainer weldApplicationContainer = new WeldApplicationContainer();
        assertNull( weldApplicationContainer.getDescriptor() );
        assertTrue( weldApplicationContainer.start( null ) );
        assertTrue( weldApplicationContainer.stop( null ) );
        assertFalse( weldApplicationContainer.suspend() );
        assertFalse( weldApplicationContainer.resume() );
        assertNull( weldApplicationContainer.getClassLoader() );
    }
}

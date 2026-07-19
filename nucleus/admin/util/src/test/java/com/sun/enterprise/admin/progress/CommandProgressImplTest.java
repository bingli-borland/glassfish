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


package com.sun.enterprise.admin.progress;

import com.astra.enterprise.api.admin.ProgressStatus;
import com.astra.enterprise.api.admin.progress.ProgressStatusImpl;
import com.astra.enterprise.api.admin.progress.ProgressStatusMirroringImpl;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

/**
 *
 * @author mmares
 */
public class CommandProgressImplTest {
    
    public CommandProgressImplTest() {
    }

//    @BeforeClass
//    public static void setUpClass() throws Exception {
//    }
//
//    @AfterClass
//    public static void tearDownClass() throws Exception {
//    }


    @Test
    public void testCreateMirroringChild() {
        CommandProgressImpl cp = new CommandProgressImpl("first", "a");
        cp.setTotalStepCount(2);
        ProgressStatusMirroringImpl ch1 = cp.createMirroringChild(1);
        assertNotNull(ch1);
        ProgressStatus ch2 = cp.createChild(1);
        assertNotNull(ch1);
        assertTrue(ch2 instanceof ProgressStatusImpl);
    }
    
}

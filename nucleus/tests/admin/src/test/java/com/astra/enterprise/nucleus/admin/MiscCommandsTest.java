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


package com.astra.enterprise.nucleus.admin;

import static com.astra.enterprise.tests.utils.NucleusTestUtils.*;
import static org.testng.AssertJUnit.assertTrue;
import org.testng.annotations.Test;

/**
 *
 * @author Tom Mueller
 */
@Test(testName="MiscCommandsTest")
public class MiscCommandsTest {
    
    public void uptime() {
        assertTrue(nadmin("uptime"));
    }

    public void version1() {
        assertTrue(nadmin("version"));
    }

    public void version2() {
        assertTrue(nadmin("stop-domain"));
        assertTrue(nadmin("version", "--local"));
        assertTrue(nadmin("start-domain"));
    }

}

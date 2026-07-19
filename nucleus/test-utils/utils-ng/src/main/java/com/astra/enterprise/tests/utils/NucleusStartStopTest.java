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


package com.astra.enterprise.tests.utils;

import static com.astra.enterprise.tests.utils.NucleusTestUtils.*;
import static org.testng.AssertJUnit.assertTrue;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class NucleusStartStopTest {
        
    @BeforeSuite 
    public void setUp() {
        assertTrue(nadmin("start-domain"));
    }
    
    @AfterSuite
    public void tearDown() {
        assertTrue(nadmin("stop-domain"));
    }
    
   
}

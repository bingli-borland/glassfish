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


package com.oracle.cdi.devtest.runner.test;

import com.astra.enterprise.tests.utils.NucleusStartStopTest;
import com.astra.enterprise.tests.utils.NucleusTestUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * This tests failure cases
 * 
 * @author jwells
 *
 */
public class NegativeTest extends NucleusStartStopTest {
    private final static String NORMAL_WITH_FINALS_JAR = "negative/normalScopeWithFinal/target/normalScopeWithFinal.jar";
    private final static String SOURCE_HOME = System.getProperty("source.home", "$");
    private final static String SOURCE_HOME_CDI = "/appserver/tests/cdi/";
    
    private static String getDeployablePath(String endPath) {
        if (!SOURCE_HOME.startsWith("$")) {
            return SOURCE_HOME + SOURCE_HOME_CDI + endPath;
        }
        
        return endPath;
    }
    
    /**
     * This test currently fails due to a possible bug in Weld
     */
    @Test
    public void testNormalScopeWithFinalsDoesNotDeploy() {
        String deployPath = getDeployablePath(NORMAL_WITH_FINALS_JAR);
        
        boolean success = NucleusTestUtils.nadmin("deploy", deployPath);
        
        // Should have failed
        Assert.assertFalse(success); 
    }
}

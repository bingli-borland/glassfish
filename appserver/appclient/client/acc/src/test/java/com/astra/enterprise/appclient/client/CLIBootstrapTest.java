/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.appclient.client;

import com.astra.enterprise.appclient.client.acc.UserError;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Tim Quinn
 */
public class CLIBootstrapTest {

    public CLIBootstrapTest() {
    }

    @BeforeClass
    public static void setUpClass() throws Exception {
        
    }

    @AfterClass
    public static void tearDownClass() throws Exception {
    }

    @Before
    public void setUp() {
        System.setProperty(CLIBootstrap.ENV_VAR_PROP_PREFIX + "AS_JAVA", "");
        System.setProperty(CLIBootstrap.ENV_VAR_PROP_PREFIX + "JAVA_HOME", "");
        System.setProperty(CLIBootstrap.ENV_VAR_PROP_PREFIX + "PATH",
                System.getenv("PATH"));
        System.setProperty(CLIBootstrap.ENV_VAR_PROP_PREFIX + "_AS_INSTALL",
                "/Users/Tim/asgroup/v3/H/publish/glassfish5/glassfish");
    }

    @After
    public void tearDown() {
    }

    @Ignore
    @Test
    public void testChooseJavaASJAVAAsCurrent() {
        runTest("AS_JAVA");
    }

    @Ignore
    @Test
    public void testChooseJavaJAVAHOMEAsCurrent() {
        runTest("JAVA_HOME");
    }


    @Ignore
    @Test
    public void testChooseJavaASJAVAAsBad() {
        runTestUsingBadLocation("AS_JAVA");
    }
    
    @Ignore
    @Test
    public void testChooseJAVAHOMEAsBad() {
        runTestUsingBadLocation("JAVA_HOME");
    }
    
    private void runTestUsingBadLocation(final String envVarName) {
        try {
            final CLIBootstrap boot = new CLIBootstrap();
            System.setProperty(CLIBootstrap.ENV_VAR_PROP_PREFIX + envVarName,
                        "shouldnotexistanywhere");
            CLIBootstrap.JavaInfo javaInfo = boot.initJava();
            
        } catch (UserError ex) {
            /*
             * We expect this exception because we tried to use a non-sensical
             * setting for the java location.
             */
        }
    }

    private void runTest(final String envVarName) {
        System.setProperty(CLIBootstrap.ENV_VAR_PROP_PREFIX + envVarName,
                       System.getProperty("java.home"));
        try {
            final CLIBootstrap boot = new CLIBootstrap();
            CLIBootstrap.JavaInfo javaInfo = boot.initJava();
            if (javaInfo == null) {
                fail("chooseJava found no match; expected to match on " + envVarName);
            }
            if ( ! javaInfo.toString().equals(envVarName)) {
                fail("Expected to choose " + envVarName + " but chose " + javaInfo.toString() + " instead");
            }
            if ( ! javaInfo.isValid()) {
                fail("Correctly chose " + envVarName + " but it should have been valid, derived as it was from PATH, but was not");
            }
        } catch (UserError ex) {
            fail(ex.getMessage());
        }
    }

}

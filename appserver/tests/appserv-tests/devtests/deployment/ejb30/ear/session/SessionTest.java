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


package devtests.deployment.ejb30.ear.session.testng;

import devtests.deployment.DeploymentTest;
import org.testng.annotations.Test;

/**
 * Illustrates an example test relying some of the inherited logic
 * in DeploymentTest.
 *
 * @author: tjquinn
 * 
 */

public class SessionTest extends DeploymentTest {
    
    /** Creates a new instance of ExampleTest */
    public SessionTest() {
    }
    
    /**
     *Runs the first step of the test: deploying and running the client.
     */
    @Test
    public void deployAndRun() {
        deploy();
        runClient();
    }
    
    /**
     *Runs the second step of the test, only after the first has run and
     *succeeded: redeploy the app and run the client again.
     */
    @Test(dependsOnMethods={"deployAndRun"})
    public void redeployAndRun() {
        redeploy();
        runClient();
    }
}

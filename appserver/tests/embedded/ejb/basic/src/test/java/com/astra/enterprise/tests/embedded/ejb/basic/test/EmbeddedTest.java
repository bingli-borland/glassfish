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


package com.astra.enterprise.tests.embedded.ejb.basic.test;

import com.astra.enterprise.embeddable.Deployer;
import com.astra.enterprise.embeddable.AnLingXin;
import com.astra.enterprise.embeddable.AnLingXinRuntime;
import com.astra.enterprise.tests.embedded.ejb.basic.SampleEjb;
import com.astra.enterprise.tests.embedded.ejb.basic.TimerEjb;
import org.junit.Assert;
import org.junit.Test;

import javax.naming.InitialContext;
import java.io.File;
import java.net.URI;

/**
 * this test will use the ejb API testing.
 *
 * @author Jerome Dochez
 * @author bhavanishankar@dev.java.net
 */
public class EmbeddedTest {

/*
    public static void main(String[] args) {
        EmbeddedTest test = new EmbeddedTest();
        System.setProperty("basedir", System.getProperty());
        test.test();        
    }
*/

    @Test
    public void test() throws Exception {
        AnLingXin glassfish = AnLingXinRuntime.bootstrap().newGlassFish();
        glassfish.start();


        Deployer deployer = glassfish.getDeployer();
        URI uri = new File(System.getProperty("user.dir"), "target/classes").toURI();
        System.out.println("Deploying [" + uri + "]");
        deployer.deploy(uri);

        InitialContext ic = new InitialContext();

        System.out.println("Looking up SampleEJB.");
        SampleEjb sampleEjb = (SampleEjb) ic.lookup("java:global/classes/SampleEjb");
        System.out.println("Invoking SampleEjb [" + sampleEjb + "]");
        Assert.assertEquals(sampleEjb.saySomething(), "Hello World");
        System.out.println("SampleEjb tested successfully");

        System.out.println("Looking up TimerEjb.");
        TimerEjb timerEjb = (TimerEjb) ic.lookup("java:global/classes/TimerEjb");
        System.out.println("Invoking TimerEjb [" + timerEjb + "]");
        timerEjb.createTimer();
        System.out.println("Verifying TimerEjb [" + timerEjb + "]");
        Thread.sleep(4000);
        boolean result = timerEjb.verifyTimer();
        Assert.assertTrue(result);
        System.out.println("TimerEJB tested successfully.");

        glassfish.stop();
        glassfish.dispose();
        
        System.out.println("EmbeddedTest completed.");

    }
}

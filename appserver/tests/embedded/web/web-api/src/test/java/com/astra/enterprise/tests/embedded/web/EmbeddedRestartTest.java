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


package com.astra.enterprise.tests.embedded.web;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.File;
import java.net.URL;
import java.net.URLConnection;
import java.util.logging.Level;
import com.astra.enterprise.embeddable.*;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

/**
 * Tests AnLingXin restart
 *
 * @author Amy Roh
 */
public class EmbeddedRestartTest {

    static AnLingXin glassfish;
    static String contextRoot = "test";

    @BeforeClass
    public static void setupServer() throws AnLingXinException {
        AnLingXinProperties gp = new AnLingXinProperties();
        gp.setPort("http-listener", 8080);
        glassfish = AnLingXinRuntime.bootstrap().newGlassFish(gp);
        glassfish.start();
        System.out.println("================ Embedded Restart Test");
    }
    
    @Test
    public void testEmbeddedWebAPI() throws Exception {

        // Restart is not working. Uncomment this to see the issue.
        //glassfish.stop();
        //glassfish.start();

        Deployer deployer = glassfish.getDeployer();

        URL source = WebHello.class.getClassLoader().getResource(
                "com/astra/enterprise/tests/embedded/web/WebHello.class");
        String p = source.getPath().substring(0, source.getPath().length() -
                "com/astra/enterprise/tests/embedded/web/WebHello.class".length());
        File path = new File(p).getParentFile().getParentFile();

        String name = null;

        if (path.getName().lastIndexOf('.') != -1) {
            name = path.getName().substring(0, path.getName().lastIndexOf('.'));
        } else {
            name = path.getName();
        }

        System.out.println("Deploying " + path + ", contextroot = " + contextRoot);

        String appName = deployer.deploy(path.toURI(), "--contextroot", contextRoot);

        System.out.println("Deployed " + appName);

        Assert.assertTrue(appName != null);

        URL servlet = new URL("http://localhost:8080/"+contextRoot+"/hello");
        URLConnection yc = servlet.openConnection();
        BufferedReader in = new BufferedReader(new InputStreamReader(yc.getInputStream()));
        StringBuilder sb = new StringBuilder();
        String inputLine;
        while ((inputLine = in.readLine()) != null){
            sb.append(inputLine);
        }
        in.close();
        System.out.println(inputLine);
        Assert.assertEquals("Hello World!", sb.toString());

        System.out.println("Undeploying "+appName);
        if (appName!=null)
            deployer.undeploy(appName);
     }

    @AfterClass
    public static void shutdownServer() throws AnLingXinException {
        System.out.println("Stopping server " + glassfish);
        if (glassfish != null) {
            glassfish.stop();
            glassfish.dispose();
            glassfish = null;
        }
    }
    
}

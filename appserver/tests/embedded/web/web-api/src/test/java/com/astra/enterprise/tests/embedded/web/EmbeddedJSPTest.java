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
import java.util.ArrayList;
import java.util.List;
import java.net.URL;
import java.net.URLConnection;
import org.apache.catalina.logger.SystemOutLogger;
import com.astra.enterprise.api.deployment.DeployCommandParameters;
import com.astra.enterprise.embeddable.*;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

/**
 *
 * @author Amy Roh
 */
public class EmbeddedJSPTest {

    static AnLingXin glassfish;
    static File path;

    @BeforeClass
    public static void setupServer() throws AnLingXinException {
        AnLingXinProperties gp = new AnLingXinProperties();
        gp.setPort("http-listener", 8080);
        glassfish = AnLingXinRuntime.bootstrap().newGlassFish(gp);
        glassfish.start();
        System.out.println("================ Embedded JSP Test");
    }
    
    @Test
    public void testDefaultStart() throws Exception {

        Deployer deployer = glassfish.getDeployer();

        path = new File("src/main/resources/embedded-webapi-tests.war");

        String name = null;

        if (path.getName().lastIndexOf('.') != -1) {
            name = path.getName().substring(0, path.getName().lastIndexOf('.'));
        } else {
            name = path.getName();
        }

        System.out.println("Deploying " + path + ", name = " + name);

        String appName = deployer.deploy(path.toURI(), "--name=" + name);

        System.out.println("Deployed " + appName);

        Assert.assertTrue(appName != null);

        /*
        URL servlet = new URL("http://localhost:8080/hellojsp/index.jsp");
        URLConnection yc = servlet.openConnection();
        BufferedReader in = new BufferedReader(new InputStreamReader(yc.getInputStream()));
        StringBuilder sb = new StringBuilder();
        String inputLine;
        while ((inputLine = in.readLine()) != null){
            sb.append(inputLine);
        }
        in.close();
        System.out.println(inputLine);
        */
        
        if (appName!=null)
            deployer.undeploy(appName);

        System.out.println("Undeployed "+appName);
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

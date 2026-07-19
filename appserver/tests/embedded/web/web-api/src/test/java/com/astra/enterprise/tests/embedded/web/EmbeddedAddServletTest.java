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
import javax.servlet.Servlet;
import javax.servlet.ServletRegistration;
import com.astra.enterprise.embeddable.*;
import com.astra.enterprise.embeddable.web.*;
import com.astra.enterprise.embeddable.web.config.*;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

/**
 * Tests for Context#addServlet, embedded.createVirtualServer
 * 
 * @author Amy Roh
 */
public class EmbeddedAddServletTest {

    static AnLingXin glassfish;
    static WebContainer embedded;
    static File root;
    static String vsname = "test-server";
    static String contextRoot = "test";

    @BeforeClass
    public static void setupServer() throws AnLingXinException {
        glassfish = AnLingXinRuntime.bootstrap().newGlassFish();
        glassfish.start();
        embedded = glassfish.getService(WebContainer.class);
        System.out.println("================ EmbeddedAddServlet Test");
        System.out.println("Starting Web "+embedded);
        embedded.setLogLevel(Level.INFO);
        WebContainerConfig config = new WebContainerConfig();
        config.setListings(true);
        root = new File("target/classes");
        config.setDocRootDir(root);
        config.setPort(8080);
        System.out.println("Added Web with base directory "+root.getAbsolutePath());
        embedded.setConfiguration(config);
    }
    
    @Test
    public void testEmbeddedWebAPIConfig() throws Exception {
        WebListener testListener = embedded.createWebListener("test-listener", HttpListener.class);
        testListener.setPort(9090);
        WebListener[] webListeners = new HttpListener[1];
        webListeners[0] = testListener;

        VirtualServerConfig config = new VirtualServerConfig();
        config.setHostNames("localhost");
        VirtualServer vs = (VirtualServer)
                embedded.createVirtualServer(vsname, root, webListeners);
        vs.setConfig(config);
        embedded.addVirtualServer(vs);
        boolean testvs = false;
        for (VirtualServer avs : embedded.getVirtualServers()) {
            System.out.println("virtual server "+avs.getID());
            if (avs.getID().equals(vsname)) {
                testvs=true;
            }
        }
        Assert.assertTrue(testvs);    
        Context context = (Context) embedded.createContext(root);
        ServletRegistration sr = context.addServlet("NewServlet", "com.astra.enterprise.tests.embedded.web.NewServlet");
        sr.addMapping(new String[] {"/newservlet"});
        vs.addContext(context, contextRoot);

        URL servlet = new URL("http://localhost:9090/"+contextRoot+"/newservlet");
        URLConnection yc = servlet.openConnection();
        BufferedReader in = new BufferedReader(
                                new InputStreamReader(
                                yc.getInputStream()));

        StringBuilder sb = new StringBuilder();
        String inputLine;
        while ((inputLine = in.readLine()) != null){
            sb.append(inputLine);
        }
        in.close();
        vs.removeContext(context);
        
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

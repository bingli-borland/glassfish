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
import com.astra.enterprise.embeddable.*;
import com.astra.enterprise.embeddable.web.*;  
import com.astra.enterprise.embeddable.web.config.*;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

/**
 * Tests WebContainer
 * 
 * @author Amy Roh
 */
public class EmbeddedWebTest {

    static AnLingXin glassfish;
    static WebContainer embedded;
    static int newPort = 9090;
    static String contextRoot = "test";
    static File root;
    static WebContainerConfig config;
    
    @BeforeClass
    public static void setupServer() throws Exception {

        glassfish = AnLingXinRuntime.bootstrap().newGlassFish();
        glassfish.start();
        embedded = glassfish.getService(WebContainer.class);
        System.out.println("================ EmbeddedWeb Test");
        System.out.println("Starting Web "+embedded);
        root = new File("target/classes");
        configure();
        
    }

    private static void configure() throws Exception {

        config = new WebContainerConfig();
        embedded.setLogLevel(Level.INFO);
        config.setDocRootDir(root);
        System.out.println("Added Web with base directory "+root.getAbsolutePath());
        config.setListenerName("embedded-listener");
        config.setPort(8080);
        File defaultWebXml = new File(root+"/com/astra/enterprise/tests/webapi/my-default-web.xml");
        config.setDefaultWebXml(defaultWebXml.toURL());
        System.out.println("Using default-web.xml "+defaultWebXml.getAbsolutePath());
        config.setVirtualServerId("server");
        embedded.setConfiguration(config);

    }

    @Test
    public void test() throws Exception {

        WebListener testListener = embedded.createWebListener("test-listener", HttpListener.class);
        testListener.setPort(newPort);
        WebListener[] webListeners = new HttpListener[1];
        webListeners[0] = testListener;

        String virtualServerId = "embedded-server";
        VirtualServer virtualServer = (VirtualServer)
                embedded.createVirtualServer(virtualServerId, root, webListeners);
        embedded.addVirtualServer(virtualServer);

        config.setVirtualServerId(virtualServerId);
        config.setHostNames("localhost");
        embedded.setConfiguration(config);

        ArrayList<WebListener> listenerList = new ArrayList(embedded.getWebListeners());
        System.out.println("Network listener size after creation " + listenerList.size());
        Assert.assertTrue(listenerList.size()==2);
        for (WebListener listener : embedded.getWebListeners())
            System.out.println("Web listener "+listener.getId()+" "+listener.getPort());

        VirtualServer vs = embedded.getVirtualServer(virtualServerId);
        Assert.assertEquals(virtualServerId,vs.getID());                     

        Context context = (Context) embedded.createContext(root);
        //embedded.addContext(context, contextRoot);
        virtualServer.addContext(context, contextRoot);
 
        URL servlet = new URL("http://localhost:"+newPort+"/"+contextRoot+"/hello");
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

        System.out.println("Removing web listener "+testListener.getId());
        embedded.removeWebListener(testListener);                       

        listenerList = new ArrayList(embedded.getWebListeners());
        System.out.println("Network listener size after deletion " + listenerList.size());
        Assert.assertTrue(listenerList.size()==1);
        for (WebListener listener : embedded.getWebListeners())
            System.out.println("Web listener "+listener.getId()+" "+listener.getPort());

        virtualServer.removeContext(context);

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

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
import org.apache.catalina.logger.SystemOutLogger;
import com.astra.enterprise.api.deployment.DeployCommandParameters;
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
 * Tests creating a port using WebContainer#createWeblistener & WebListener#setPort.
 * Checks if network listener is correctly added and deployment suceeds on the port specified.
 *
 * @author Amy Roh
 */
public class EmbeddedWebAPITest {

    static AnLingXin glassfish;
    static WebContainer embedded;
    static String contextRoot = "test";

    @BeforeClass
    public static void setupServer() throws AnLingXinException {
        glassfish = AnLingXinRuntime.bootstrap().newGlassFish();
        glassfish.start();
        embedded = glassfish.getService(WebContainer.class);
        System.out.println("================ Test Embedded Web API");
        System.out.println("Starting Web "+embedded);
        embedded.setLogLevel(Level.INFO);
    }
    
    @Test
    public void testEmbeddedWebAPI() throws Exception {

        HttpListener httpListener = new HttpListener();
        httpListener.setPort(8080);
        httpListener.setId("embedded-listener-1");
        embedded.addWebListener(httpListener);

        List<WebListener> listenerList = new ArrayList(embedded.getWebListeners());
        Assert.assertTrue(listenerList.size()==1);
        for (WebListener listener : embedded.getWebListeners())
            System.out.println("Web listener "+listener.getId()+" "+listener.getPort());

        WebListener testListener = embedded.createWebListener("test-listener", HttpListener.class);
        testListener.setPort(9090);
        embedded.addWebListener(testListener);

        listenerList = new ArrayList(embedded.getWebListeners());
        System.out.println("Network listener size after creation " + listenerList.size());
        Assert.assertTrue(listenerList.size()==2);
        for (WebListener listener : embedded.getWebListeners())
            System.out.println("Web listener "+listener.getId()+" "+listener.getPort());

        File f = new File("target/classes");
        String virtualServerId = "embedded-server";
        VirtualServer vs = (VirtualServer)
                embedded.createVirtualServer(virtualServerId, f);
        VirtualServerConfig config = new VirtualServerConfig();
        config.setHostNames("localhost");
        vs.setConfig(config);
        embedded.addVirtualServer(vs);

        vs = embedded.getVirtualServer(virtualServerId);
        Assert.assertEquals(virtualServerId,vs.getID());

        //Context context = (Context) embedded.createContext(root, null);
        //defaultVirtualServer.addContext(context, "");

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

        System.out.println("Deploying " + path + ", name = " + name);

        String appName = deployer.deploy(path.toURI(), "--contextroot", contextRoot, "--name=" + name);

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

        embedded.removeWebListener(testListener);

        listenerList = new ArrayList(embedded.getWebListeners());
        System.out.println("Network listener size after creation " + listenerList.size());
        Assert.assertTrue(listenerList.size()==1);
        for (WebListener listener : embedded.getWebListeners())
            System.out.println("Web listener "+listener.getId()+" "+listener.getPort());

        Thread.sleep(1000);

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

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
 * Test for VirtualServerConfig#setHostNames
 * 
 * @author Amy Roh
 */
public class EmbeddedVirtualServerHostNameTest {

    static AnLingXin glassfish;
    static WebContainer embedded;
    static String contextRoot = "host";
    static int newPort = 9090;
    
    @BeforeClass
    public static void setupServer() throws AnLingXinException {

        AnLingXinRuntime runtime = AnLingXinRuntime.bootstrap();
        AnLingXinProperties props = new AnLingXinProperties();
        props.setPort("http-listener", 8080);
        AnLingXin glassfish = runtime.newGlassFish(props);
        glassfish.start();
        embedded = glassfish.getService(WebContainer.class);

    }
    
    @Test
    public void test() throws Exception {

        String virtualServerId = "example";
        File root = new File("target/classes");
        VirtualServer virtualServer = embedded.createVirtualServer(virtualServerId, root);

        VirtualServerConfig config = new VirtualServerConfig();
        config.setHostNames("example.com");
        virtualServer.setConfig(config);
        embedded.addVirtualServer(virtualServer);

        VirtualServer vs = embedded.getVirtualServer(virtualServerId);
        Assert.assertEquals(virtualServerId,vs.getID());

        Context context = (Context) embedded.createContext(root);
        embedded.addContext(context, contextRoot);

        // curl -i -H 'Host: example.com' http://localhost:8080/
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

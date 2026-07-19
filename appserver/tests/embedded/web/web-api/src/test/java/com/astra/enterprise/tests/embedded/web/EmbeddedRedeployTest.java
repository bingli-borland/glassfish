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
 * Tests redeploy scenario
 * 
 * @author Amy Roh
 */
public class EmbeddedRedeployTest {

    static AnLingXin glassfish;
    static WebContainer embedded;
    static File root;                
    static String contextRoot = "/embedded-redeploy";

    @BeforeClass
    public static void setupServer() throws AnLingXinException {
        glassfish = AnLingXinRuntime.bootstrap().newGlassFish();
        glassfish.start();
        embedded = glassfish.getService(WebContainer.class);
        System.out.println("================ EmbeddedRemoveContext Test");
        System.out.println("Starting Web "+embedded);
        embedded.setLogLevel(Level.INFO);
        WebContainerConfig config = new WebContainerConfig();
        root = new File("target/classes");
        config.setDocRootDir(root);
        config.setListings(true);
        config.setPort(8080);
        System.out.println("Added Web with base directory "+root.getAbsolutePath());
        embedded.setConfiguration(config);
    }
    
    @Test
    public void test() throws Exception {

        Context context = embedded.createContext(root);
        embedded.addContext(context, contextRoot);

        VirtualServer vs = embedded.getVirtualServer("server");
        String path = vs.getContext(contextRoot).getPath();
        Assert.assertEquals(path, contextRoot);
        invoke();

        embedded.removeContext(context);
        Assert.assertNull(vs.getContext(contextRoot));

        embedded.addContext(context, contextRoot);
        Assert.assertEquals(path, contextRoot);

        invoke();

        embedded.removeContext(context);
        Assert.assertNull(vs.getContext(contextRoot));

    }

    private void invoke() throws Exception {
        URL servlet = new URL("http://localhost:8080/"+contextRoot+"/hello");
        URLConnection yc = servlet.openConnection();
        BufferedReader in = new BufferedReader(
                                new InputStreamReader(
                                yc.getInputStream()));

        StringBuilder sb = new StringBuilder();
        String inputLine;
        while ((inputLine = in.readLine()) != null){
            sb.append(inputLine);
        }
        System.out.println(sb);
        in.close();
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

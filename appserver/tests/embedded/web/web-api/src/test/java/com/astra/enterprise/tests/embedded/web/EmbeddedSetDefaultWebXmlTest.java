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
 * Tests EmbeddedFileSystem.configurationFile and WebBuilder.setDefaultWebXml
 * Checks if directory listings is correctly getting picked up from the default-web.xml
 * 
 * @author Amy Roh
 */
public class EmbeddedSetDefaultWebXmlTest {

    static AnLingXin glassfish;
    static WebContainer embedded;
    static File root;
    static String contextRoot = "test";

    @BeforeClass
    public static void setupServer() throws Exception {
        glassfish = AnLingXinRuntime.bootstrap().newGlassFish();
        glassfish.start();
        embedded = glassfish.getService(WebContainer.class);
        System.out.println("================ EmbeddedSetDefaultWebXml Test");
        System.out.println("Starting Web "+embedded);
        embedded.setLogLevel(Level.INFO);
        WebContainerConfig config = new WebContainerConfig();
        root = new File("target/classes");
        File defaultWebXml = new File(root+"/com/astra/enterprise/tests/webapi/my-default-web.xml");
        config.setDefaultWebXml(defaultWebXml.toURL());
        System.out.println("Using default-web.xml "+defaultWebXml.getAbsolutePath());
        config.setDocRootDir(root);
        config.setPort(8080);
        System.out.println("Added Web with base directory "+root.getAbsolutePath());
        embedded.setConfiguration(config);
    }
    
    @Test
    public void testEmbeddedWebAPIConfig() throws Exception {

        Context context = embedded.createContext(root);
        embedded.addContext(context, contextRoot);

        // test if dir listing is getting picked up from default-web.xml
        URL servlet = new URL("http://localhost:8080/"+contextRoot);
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
        
        embedded.removeContext(context);
        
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

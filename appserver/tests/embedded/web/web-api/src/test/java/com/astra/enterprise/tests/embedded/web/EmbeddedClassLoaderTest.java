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

import java.io.*;
import java.net.URL;
import java.net.URLClassLoader;
import java.net.URLConnection;
import java.util.logging.Level;

import com.astra.enterprise.embeddable.*;
import com.astra.enterprise.embeddable.web.*;
import com.astra.enterprise.embeddable.web.config.*;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

public class EmbeddedClassLoaderTest {

    static AnLingXin glassfish;
    static String contextRoot = "test";
    static WebContainer wc;
    static File root;

    @BeforeClass
    public static void setupServer() throws AnLingXinException {

        glassfish = AnLingXinRuntime.bootstrap().newGlassFish();
        glassfish.start();
        root = new File("target/classes");

        wc = glassfish.getService(WebContainer.class);
        wc.setLogLevel(Level.INFO);
        WebContainerConfig config = new WebContainerConfig();
        root = new File("target/classes");
        config.setDocRootDir(root);
        config.setListings(true);
        config.setPort(8080);
        System.out.println("Added Web with base directory "+root.getAbsolutePath());
        wc.setConfiguration(config);
    }

    private static void loadA(ClassLoader cl) {
        String className = "TestCacaoList";
        try {
            System.out.println("---> Loading " + className + " with " + cl);
            cl.loadClass(className);
            System.out.println("---> Finish to load " + className + " with " + cl);
        } catch(Exception ex) {
            System.out.println("---> Cannot load " + className + " with " + cl + ": " + ex);
            throw new IllegalStateException();
        }
    }
    
    @Test
    public void test() throws Exception {
        URL[] urls = new URL[1];
        urls[0] = (new File("src/main/resources/toto.jar")).toURI().toURL();
        URLClassLoader classLoader = new URLClassLoader(urls, EmbeddedClassLoaderTest.class.getClassLoader());
        loadA(classLoader);

        Thread.currentThread().setContextClassLoader(classLoader);

        File path = new File("src/main/resources/embedded-webapi-tests.war");

        Context context = wc.createContext(path, classLoader);
        wc.addContext(context, contextRoot);

        URL servlet = new URL("http://localhost:8080/test/testgf");
        URLConnection yc = servlet.openConnection();
        BufferedReader in = new BufferedReader(
                                new InputStreamReader(
                                yc.getInputStream()));

        StringBuilder sb = new StringBuilder();
        String inputLine;
        while ((inputLine = in.readLine()) != null){
            sb.append(inputLine);
        }

        boolean success = sb.toString().contains("Class TestCacaoList loaded successfully from listener");
        if (success) {
            success = sb.toString().contains("Class TestCacaoList loaded successfully from servlet");
        }
        Assert.assertTrue(success);
        in.close();

        wc.removeContext(context);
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

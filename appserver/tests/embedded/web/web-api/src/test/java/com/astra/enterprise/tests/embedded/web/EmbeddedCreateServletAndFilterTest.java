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
import java.util.EnumSet;
import java.util.List;
import javax.servlet.Filter;
import javax.servlet.FilterRegistration;
import javax.servlet.DispatcherType;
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
 * Tests for Context createServlet & createFilter using class to default virtual server
 * 
 * @author Amy Roh
 */
public class EmbeddedCreateServletAndFilterTest {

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
        System.out.println("================ EmbeddedAddServletAndFilterByClassNameTest Test");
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
    public void testEmbeddedAddServletDefaultVS() throws Exception {

        VirtualServer vs = embedded.getVirtualServer("server");
        System.out.println("Default virtual server "+vs);
        Context context = (Context) embedded.createContext(root);

        Class<NewFilterServlet> servletCl = (Class<NewFilterServlet>)
            Class.forName("com.astra.enterprise.tests.embedded.web.NewFilterServlet");
        NewFilterServlet filterServlet = context.createServlet(servletCl);
        ServletRegistration sr = context.addServlet("NewFilterServlet", filterServlet);
        sr.setInitParameter("servletInitName", "servletInitValue");
        sr.addMapping("/newFilterServlet");

        Class<NewFilter> filterCl = (Class<NewFilter>)
            Class.forName("com.astra.enterprise.tests.embedded.web.NewFilter");
        NewFilter filter = context.createFilter(filterCl);
        FilterRegistration fr = context.addFilter("NewFilter", filter);
        fr.setInitParameter("filterInitName", "filterInitValue");
        fr.addMappingForServletNames(EnumSet.of(DispatcherType.REQUEST),
                                     true, "NewFilterServlet");

        vs.addContext(context, contextRoot);

        URL servlet = new URL("http://localhost:8080/"+contextRoot+"/newFilterServlet");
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

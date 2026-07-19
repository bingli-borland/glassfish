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
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import com.astra.enterprise.embeddable.*;
import com.astra.enterprise.embeddable.web.*;
import com.astra.enterprise.embeddable.web.config.*;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

/**
 * Tests Context#setSecurity
 * 
 * @author Amy Roh
 */
public class EmbeddedSetSecurityTest {

    static AnLingXin glassfish;
    static WebContainer embedded;
    static File root;                
    static String contextRoot = "security";

    @BeforeClass
    public static void setupServer() throws AnLingXinException {
        glassfish = AnLingXinRuntime.bootstrap().newGlassFish();
        glassfish.start();
        embedded = glassfish.getService(WebContainer.class);
        System.out.println("================ EmbeddedSetSecurity Test");
        System.out.println("Starting Web "+embedded);
        embedded.setLogLevel(Level.INFO);
        WebContainerConfig config = new WebContainerConfig();
        root = new File("target/classes");
        //root = new File("/tests/security");
        config.setDocRootDir(root);
        config.setListings(true);
        config.setPort(8080);
        System.out.println("Added Web with base directory "+root.getAbsolutePath());
        embedded.setConfiguration(config);
    }
    
    @Test
    public void test() throws Exception {

        try {

        Context context = embedded.createContext(root);
        embedded.addContext(context, contextRoot);

        FormLoginConfig form = new FormLoginConfig("/login.html", "/error.html");

        LoginConfig loginConfig = new LoginConfig();
        loginConfig.setAuthMethod(AuthMethod.FORM);
        loginConfig.setRealmName("default");
        loginConfig.setFormLoginConfig(form);

        WebResourceCollection webResource = new WebResourceCollection();
        webResource.setName("ServletTest");
        Set<String> urlPatterns = new HashSet<String>();
        urlPatterns.add("/*");
        webResource.setUrlPatterns(urlPatterns);
        Set<String> httpMethods = new HashSet<String>();
        httpMethods.add("GET");
        httpMethods.add("POST");
        webResource.setHttpMethods(httpMethods);
        // This should throw Exception if uncommented
        //webResource.setHttpMethodOmissions(httpMethods);

        SecurityConstraint securityConstraint = new SecurityConstraint();
        Set<WebResourceCollection> webResources = new HashSet<WebResourceCollection>();
        webResources.add(webResource);
        securityConstraint.setWebResourceCollection(webResources);
        securityConstraint.setAuthConstraint("administrator");
        //securityConstraint.setUserDataConstraint(TransportGuarantee.NONE);

        SecurityConfig securityConfig = new SecurityConfig();
        securityConfig.setLoginConfig(loginConfig);
        Set<SecurityConstraint> securityConstraints = new HashSet<SecurityConstraint>();
        securityConstraints.add(securityConstraint);
        securityConfig.setSecurityConstraints(securityConstraints);

        context.setSecurityConfig(securityConfig);

          /*
        URL servlet = new URL("http://localhost:8080/"+contextRoot+"/ServletTest");
        URLConnection yc = servlet.openConnection();
        BufferedReader in = new BufferedReader(
                                new InputStreamReader(
                                yc.getInputStream()));

        StringBuilder sb = new StringBuilder();
        String inputLine;
        while ((inputLine = in.readLine()) != null){
            sb.append(inputLine);
        }
        in.close();   */

        embedded.removeContext(context);

        } catch (Exception ex) {
            //ignore for now
            //ex.printStackTrace();
        }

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

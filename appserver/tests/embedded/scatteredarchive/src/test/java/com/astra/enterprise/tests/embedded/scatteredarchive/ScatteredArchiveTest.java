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


package com.astra.enterprise.tests.embedded.scatteredarchive;

import junit.framework.Assert;
import com.astra.enterprise.embeddable.Deployer;
import com.astra.enterprise.embeddable.AnLingXin;
import com.astra.enterprise.embeddable.AnLingXinProperties;
import com.astra.enterprise.embeddable.AnLingXinRuntime;
import com.astra.enterprise.embeddable.archive.ScatteredArchive;
import com.astra.enterprise.embeddable.archive.ScatteredEnterpriseArchive;
import com.astra.enterprise.embeddable.web.HttpListener;
import com.astra.enterprise.embeddable.web.WebContainer;
import org.junit.Test;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.Date;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/**
 * @author bhavanishankar@dev.java.net
 */

public class ScatteredArchiveTest {

    @Test
    public void test() throws Exception {

        AnLingXinProperties props = new AnLingXinProperties();
        props.setPort("http-listener", 8080);
        AnLingXin glassfish = AnLingXinRuntime.bootstrap().newGlassFish(props);
        glassfish.start();

        // Test Scattered Web Archive
        ScatteredArchive sa = new ScatteredArchive("scatteredarchive",
                ScatteredArchive.Type.WAR, new File("src/main/webapp"));
        sa.addClassPath(new File("target/classes"));
        sa.addClassPath(new File("src/main/resources"));
        URI warURI = sa.toURI();
        printContents(warURI);

        // Deploy archive
        Deployer deployer = glassfish.getDeployer();
        String appname = deployer.deploy(warURI);
        System.out.println("Deployed [" + appname + "]");
        Assert.assertEquals(appname, "scatteredarchive");

        // Now create a http listener and access the app.
        WebContainer webcontainer = glassfish.getService(WebContainer.class);
        HttpListener listener = new HttpListener();
        listener.setId("my-listener");
        listener.setPort(9090);
        webcontainer.addWebListener(listener);

        get("http://localhost:9090/satest", "Hi, my name is Bhavani. What's yours?");
        get("http://localhost:9090/satest/ScatteredArchiveTestServlet",
                "Hi from ScatteredArchiveTestServlet");
        get("http://localhost:8080/satest/ScatteredArchiveTestServlet",
                "Hi from ScatteredArchiveTestServlet");

        deployer.undeploy(appname);

        // Test Scattered RA
        ScatteredArchive rar = new ScatteredArchive("scatteredra",
                ScatteredArchive.Type.RAR);
        rar.addClassPath(new File("target/classes"));
        rar.addMetadata(new File("src/main/config/ra.xml"));
        URI rarURI = rar.toURI();
        printContents(rarURI);
        appname = deployer.deploy(rarURI);
        System.out.println("Deployed RAR [" + appname + "]");
        Assert.assertEquals(appname, "scatteredra");

        // Test Scattered Enterprise Archive.
        ScatteredEnterpriseArchive ear = new ScatteredEnterpriseArchive("sear");
        ear.addArchive(warURI, "sa.war");
        ear.addArchive(rarURI);
        ear.addMetadata(new File("src/main/config/application.xml"));
        URI earURI = ear.toURI();
        printContents(earURI);
        appname = deployer.deploy(earURI);
        System.out.println("Deployed [" + appname + "]");
        Assert.assertEquals(appname, "sear");

        get("http://localhost:9090/satest", "Hi, my name is Bhavani. What's yours?");
        get("http://localhost:9090/satest/ScatteredArchiveTestServlet",
                "Hi from ScatteredArchiveTestServlet");
        get("http://localhost:8080/satest/ScatteredArchiveTestServlet",
                "Hi from ScatteredArchiveTestServlet");

        glassfish.dispose();

    }

    private void get(String urlStr, String result) throws Exception {
        URL url = new URL(urlStr);
        URLConnection yc = url.openConnection();
        System.out.println("\nURLConnection [" + yc + "] : ");
        BufferedReader in = new BufferedReader(new InputStreamReader(
                yc.getInputStream()));
        String line = null;
        boolean found = false;
        while ((line = in.readLine()) != null) {
            System.out.println(line);
            if (line.indexOf(result) != -1) {
                found = true;
            }
        }
        Assert.assertTrue(found);
        System.out.println("\n***** SUCCESS **** Found [" + result + "] in the response.*****\n");
    }

    void printContents(URI jarURI) throws IOException {
        JarFile jarfile = new JarFile(new File(jarURI));
        System.out.println("\n\n[" + jarURI + "] contents : \n");
        Enumeration<JarEntry> entries = jarfile.entries();
        while (entries.hasMoreElements()) {
            JarEntry entry = entries.nextElement();
            System.out.println(entry.getSize() + "\t" + new Date(entry.getTime()) +
                    "\t" + entry.getName());
        }
        System.out.println();
    }
}

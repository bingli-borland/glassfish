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


package com.astra.enterprise.tests.weball;

import com.astra.enterprise.grizzly.config.dom.NetworkConfig;
import com.astra.enterprise.api.deployment.DeployCommandParameters;
import com.astra.enterprise.internal.embedded.*;
import org.glassfish.api.embedded.web.*;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import com.astra.enterprise.api.admin.ServerEnvironment;

/**
 * @author Vivek Pandey
 */
public class WebAllTest {
    private static Server server = null;
    private static Port http=null;
    
    @BeforeClass
    public static void setup() throws IOException {

        //create directory 'glassfish' inside target so that it gets cleaned by itself
        EmbeddedFileSystem.Builder fsBuilder = new EmbeddedFileSystem.Builder();
        String p = System.getProperty("buildDir");
        File root = new File(p).getParentFile();
        root =new File(root, "glassfish");
        //If web container requires docroot to be there may be it should be automatically created by embedded API
        new File(root, "docroot").mkdirs();

        EmbeddedFileSystem fs = fsBuilder.instanceRoot(root).build();
        Server.Builder builder = new Server.Builder("WebAllTest");
        builder.embeddedFileSystem(fs);                
        server = builder.build();
        server.getHabitat().getService(NetworkConfig.class,
                ServerEnvironment.DEFAULT_INSTANCE_NAME);
        http = server.createPort(8080);
        Assert.assertNotNull("Failed to create port 8080!", http);
        ContainerBuilder b = server.createConfig(ContainerBuilder.Type.web);
        EmbeddedWebContainer embedded = (EmbeddedWebContainer) b.create(server);
        embedded.setConfiguration((WebBuilder)b);
        embedded.bind(http, "http");

    }

    @Test
    public void testWeb() throws Exception {
        System.out.println("Starting Web " + server);
        ContainerBuilder b = server.createConfig(ContainerBuilder.Type.web);

        System.out.println("builder is " + b);
        server.addContainer(b);
        EmbeddedDeployer deployer = server.getDeployer();
        System.out.println("Added Web");

        String p = System.getProperty("buildDir");
        System.out.println("Root is " + p);
        ScatteredArchive.Builder builder = new ScatteredArchive.Builder("sampleweb", new File(p));
        builder.resources(new File(p));
        builder.addClassPath((new File(p)).toURL());
        DeployCommandParameters dp = new DeployCommandParameters(new File(p));

        System.out.println("Deploying " + p);
        String appName = deployer.deploy(builder.buildWar(), dp);
        Assert.assertNotNull("Deployment failed!", appName);

        URL servlet = new URL("http://localhost:8080/classes/hello");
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
        System.out.println(inputLine);

        Assert.assertEquals("Hello World!", sb.toString());

        deployer.undeploy(appName, null);
    }
}

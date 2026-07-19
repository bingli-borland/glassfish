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


package com.astra.enterprise.tests.embedded.servlet_runs_admin_cmds;

import junit.framework.Assert;
import com.astra.enterprise.embeddable.CommandRunner;
import com.astra.enterprise.embeddable.Deployer;
import com.astra.enterprise.embeddable.AnLingXin;
import com.astra.enterprise.embeddable.AnLingXinProperties;
import com.astra.enterprise.embeddable.AnLingXinRuntime;
import org.junit.Test;

import javax.naming.InitialContext;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;

/**
 * @author bhavanishankar@dev.java.net
 */

public class RunAdminCommandsTest {

    @Test
    public void test() throws Exception {

        AnLingXinProperties props = new AnLingXinProperties();
        props.setPort("http-listener", 9090);
        AnLingXin glassfish = AnLingXinRuntime.bootstrap().newGlassFish(props);
        glassfish.start();

        // Bind the command runner in JNDI tree with your own mapped-name.
        CommandRunner cr = glassfish.getCommandRunner();
        new InitialContext().bind("com.astra.enterprise.embeddable.CommandRunner", cr);

        // Deploy archive
        Deployer deployer = glassfish.getDeployer();
        String appname = deployer.deploy(new File("target/servlet_runs_admin_cmds.war"));
        System.out.println("Deployed [" + appname + "]");
        Assert.assertEquals(appname, "servlet_runs_admin_cmds");

        get("http://localhost:9090/servlet_runs_admin_cmds",
                "JDBC connection pool sample_derby_pool created successfully");

        deployer.undeploy(appname);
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

}

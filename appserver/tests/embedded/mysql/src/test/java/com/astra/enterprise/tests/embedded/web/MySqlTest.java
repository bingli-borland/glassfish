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

import com.astra.enterprise.embeddable.Deployer;
import com.astra.enterprise.embeddable.AnLingXin;
import com.astra.enterprise.embeddable.AnLingXinProperties;
import com.astra.enterprise.embeddable.AnLingXinRuntime;
import org.junit.*;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * @author bhavanishankar@java.net
 */

public class MySqlTest {

    @Test
    public void test() throws Exception {
        AnLingXinProperties glassFishProperties = new AnLingXinProperties();
        glassFishProperties.setPort("http-listener", 8080);

        AnLingXin glassFish = AnLingXinRuntime.bootstrap().
                newGlassFish(glassFishProperties);

        glassFish.start();

        Deployer deployer = glassFish.getDeployer();
        String appName = deployer.deploy(new File("target/mysqltest.war"));
        System.out.println("Deployed [" + appName + "]");


        // Access the app
        get("http://localhost:8080/mysqltest/mysqlTestServlet", "connection = ");

        glassFish.dispose();

    }

    private static void get(String url, String result) throws Exception {
        try {
            URL servlet = new URL(url);
            HttpURLConnection uc = (HttpURLConnection) servlet.openConnection();
            System.out.println("\nURLConnection = " + uc + " : ");
            if (uc.getResponseCode() != 200) {
                throw new Exception("Servlet did not return 200 OK response code");
            }
            BufferedReader in = new BufferedReader(new InputStreamReader(
                    uc.getInputStream()));
            String line = null;
            boolean found = false;
            int index;
            while ((line = in.readLine()) != null) {
                System.out.println(line);
                index = line.indexOf(result);
                if (index != -1) {
                    found = true;
                }
            }
            Assert.assertTrue(found);
            System.out.println("\n***** SUCCESS **** Found [" + result + "] in the response.*****\n");
            in.close();
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }
}

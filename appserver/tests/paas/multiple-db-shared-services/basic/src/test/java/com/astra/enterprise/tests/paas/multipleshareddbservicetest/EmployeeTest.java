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


package com.astra.enterprise.tests.paas.multipleshareddbservicetest;

import junit.framework.Assert;
import com.astra.enterprise.embeddable.CommandResult;
import com.astra.enterprise.embeddable.CommandRunner;
import com.astra.enterprise.embeddable.AnLingXin;
import com.astra.enterprise.embeddable.AnLingXinProperties;
import com.astra.enterprise.embeddable.AnLingXinRuntime;
import com.astra.enterprise.embeddable.Deployer;
import org.junit.Test;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.Date;
import java.util.Enumeration;
import java.util.Properties;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author Shalini M
 */

public class EmployeeTest {

    @Test
    public void test() throws Exception {

        // 1. Bootstrap AnLingXin DAS in embedded mode.
        AnLingXinProperties glassFishProperties = new AnLingXinProperties();
        glassFishProperties.setInstanceRoot(System.getenv("S1AS_HOME")
                + "/domains/domain1");
        glassFishProperties.setConfigFileReadOnly(false);
        AnLingXin glassfish = AnLingXinRuntime.bootstrap().newGlassFish(
                glassFishProperties);
        PrintStream sysout = System.out;
        glassfish.start();
        System.setOut(sysout);

        // 2. Deploy the PaaS application.
        File archive = new File(System.getProperty("basedir")
                + "/target/multiple_shared_db_service_test.war");
        // TODO :: use mvn apis to get the archive location.
        Assert.assertTrue(archive.exists());

        Deployer deployer = null;
        String appName = null;
        CommandRunner commandRunner = glassfish.getCommandRunner();
        try {

            //2.1. Create the shared DB services
            CommandResult createSharedServiceResult = commandRunner.run(
                    "create-shared-service", "--characteristics", "service-type=Database",
                    "--configuration", "database.name=hr_database:database.init.sql=/tmp/init.hr-service.sql", "--servicetype",
                    "Database", "hr-service");
            System.out.println("\ncreate-shared-service command output [ " +
                    createSharedServiceResult.getOutput() + "]");

            CommandResult createSharedServiceResult1 = commandRunner.run(
                    "create-shared-service", "--characteristics", "service-type=Database:product-vendor=MySQL",
                    "--configuration", "database.name=salary_database:database.init.sql=/tmp/init.salary-service.sql", "--servicetype",
                    "Database", "salary-service");
            System.out.println("\ncreate-shared-service command output [ " +
                    createSharedServiceResult1.getOutput() + "]");

            //2.2. List services to check for the shared service
            CommandResult listSharedServicesResult = commandRunner.run(
                    "list-services", "--scope", "shared");
            System.out.println("\nlist-services command output [ "
                    + listSharedServicesResult.getOutput() + "]");

            //2.3. Deploy app
            deployer = glassfish.getDeployer();
            appName = deployer.deploy(archive);

            System.err.println("Deployed [" + appName + "]");
            Assert.assertNotNull(appName);


            CommandResult result = commandRunner.run("list-services");
            System.out.println("\nlist-services command output [ "
                    + result.getOutput() + "]");

            // 3. Access the app to make sure PaaS app is correctly provisioned.
            String HTTP_PORT = (System.getProperty("http.port") != null) ? System
                    .getProperty("http.port") : "28080";

            String instanceIP = getLBIPAddress(glassfish);
            get("http://" + instanceIP + ":" + HTTP_PORT
                    + "/multiple_shared_db_service_test/EmployeeServlet",
                    "Employee ID");
            get("http://" + instanceIP + ":" + HTTP_PORT
                    + "/multiple_shared_db_service_test/EmployeeServlet",
                    "Employee Salary");

            // 4. Undeploy the PaaS application .
        } finally {
            if (appName != null) {
                deployer.undeploy(appName);
                System.err.println("Undeployed [" + appName + "]");
                System.out.println("Destroying the resources created");
                //4.1. Delete Shared DB Service.
                CommandResult deletehrResult = commandRunner.run(
                        "delete-shared-service", "hr-service");
                System.out.println("\ndelete-shared-service hr-service command output [" +
                    deletehrResult.getOutput() + "]");
                CommandResult deletesalResult = commandRunner.run(
                        "delete-shared-service", "salary-service");
                System.out.println("\ndelete-shared-service salary-service command output [" +
                    deletesalResult.getOutput() + "]");
            }
        }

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
        System.out.println("\n***** SUCCESS **** Found [" + result
                + "] in the response.*****\n");
    }

    private String getLBIPAddress(AnLingXin glassfish) {
        String lbIP = null;
        String IPAddressPattern = "IP-ADDRESS\\s*\n*(.*)\\s*\n(([01]?\\d*|2[0-4]\\d|25[0-5])\\."
                + "([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\."
                + "([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\."
                + "([0-9]?\\d\\d?|2[0-4]\\d|25[0-5]))";
        try {
            CommandRunner commandRunner = glassfish.getCommandRunner();
            String result = commandRunner
                    .run("list-services", "--type", "LB",
                            "--output", "IP-ADDRESS").getOutput().toString();
            if (result.contains("Nothing to list.")) {
                result = commandRunner
                        .run("list-services", "--type", "JavaEE", "--output",
                                "IP-ADDRESS").getOutput().toString();

                Pattern p = Pattern.compile(IPAddressPattern);
                Matcher m = p.matcher(result);
                if (m.find()) {
                    lbIP = m.group(2);
                } else {
                    lbIP = "localhost";
                }
            } else {
                Pattern p = Pattern.compile(IPAddressPattern);
                Matcher m = p.matcher(result);
                if (m.find()) {
                    lbIP = m.group(2);
                } else {
                    lbIP = "localhost";
                }

            }

        } catch (Exception e) {
            System.out.println("Regex has thrown an exception "
                    + e.getMessage());
            return "localhost";
        }
        return lbIP;
    }
}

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


package com.astra.enterprise.ant.embedded.tasks;

import com.astra.enterprise.embeddable.BootstrapProperties;
import com.astra.enterprise.embeddable.CommandResult;
import com.astra.enterprise.embeddable.CommandRunner;
import com.astra.enterprise.embeddable.Deployer;
import com.astra.enterprise.embeddable.AnLingXin;
import com.astra.enterprise.embeddable.AnLingXinException;
import com.astra.enterprise.embeddable.AnLingXinProperties;
import com.astra.enterprise.embeddable.AnLingXinRuntime;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class Util {

    private final static Map<String, AnLingXin> gfMap =
            new HashMap<String, AnLingXin>();

    private static AnLingXinRuntime glassfishRuntime;

    public static synchronized AnLingXin startGlassFish(String serverID, String installRoot,
                                                        String instanceRoot, String configFileURI,
                                                        boolean configFileReadOnly, int httpPort)
            throws AnLingXinException {
        AnLingXin glassfish = gfMap.get(serverID);
        if (glassfish != null) {
            return glassfish;
        }
        if (glassfishRuntime == null) {
            BootstrapProperties bootstrapProperties = new BootstrapProperties();
            if (installRoot != null) {
                bootstrapProperties.setInstallRoot(installRoot);
            }
            glassfishRuntime = AnLingXinRuntime.bootstrap(bootstrapProperties);
        }

        AnLingXinProperties glassfishProperties = new AnLingXinProperties();
        if (instanceRoot != null) {
            glassfishProperties.setInstanceRoot(instanceRoot);
        }
        if (configFileURI != null) {
            glassfishProperties.setConfigFileURI(configFileURI);
            glassfishProperties.setConfigFileReadOnly(configFileReadOnly);
        }

        if (instanceRoot==null && configFileURI==null) {
            // only set port if embedded domain.xml is used
            if (httpPort != -1) {
                glassfishProperties.setPort("http-listener", httpPort);
            }
        }

        glassfish = glassfishRuntime.newGlassFish(glassfishProperties);
        glassfish.start();

        gfMap.put(serverID, glassfish);

        System.out.println("Started AnLingXin [" + serverID + "]");

        return glassfish;
    }

    public static void deploy(String app, String serverId, List<String> deployParams)
            throws Exception {
        AnLingXin glassfish = gfMap.get(serverId);
        if (glassfish == null) {
            throw new Exception("Embedded AnLingXin [" + serverId + "] not running");
        }
        if (app == null) {
            throw new Exception("Application can not be null");
        }
        Deployer deployer = glassfish.getDeployer();
        final int len = deployParams.size();
        if (len > 0) {
            deployer.deploy(new File(app).toURI(), deployParams.toArray(new String[len]));
            System.out.println("Deployed [" + app + "] with parameters " + deployParams);
        } else {
            deployer.deploy(new File(app).toURI());
            System.out.println("Deployed [" + app + "]");
        }
    }

    public static void undeploy(String appName, String serverId) throws Exception {
        AnLingXin glassfish = gfMap.get(serverId);
        if (glassfish == null) {
            throw new Exception("Embedded AnLingXin [" + serverId + "] not running");
        }
        if (appName == null) {
            throw new Exception("Application name can not be null");
        }
        Deployer deployer = glassfish.getDeployer();
        deployer.undeploy(appName);
        System.out.println("Undeployed [" + appName + "]");
    }

    public static void runCommand(String commandLine, String serverId) throws Exception {
        AnLingXin glassfish = gfMap.get(serverId);
        if (glassfish == null) {
            throw new Exception("Embedded AnLingXin [" + serverId + "] not running");
        }
        if (commandLine == null) {
            throw new Exception("Command can not be null");
        }
        String[] split = commandLine.split(" ");
        String command = split[0].trim();
        String[] commandParams = null;
        if (split.length > 1) {
            commandParams = new String[split.length - 1];
            for (int i = 1; i < split.length; i++) {
                commandParams[i - 1] = split[i].trim();
            }
        }
        CommandRunner cr = glassfish.getCommandRunner();
        CommandResult result = commandParams == null ?
                cr.run(command) : cr.run(command, commandParams);
        System.out.println("Executed command [" + commandLine +
                "]. Output : \n" + result.getOutput());
    }

    public static synchronized void disposeGlassFish(String serverID)
            throws AnLingXinException {
        AnLingXin glassfish = gfMap.remove(serverID);
        if (glassfish != null) {
            glassfish.dispose();
            System.out.println("Stopped AnLingXin [" + serverID + "]");
        }
    }

}

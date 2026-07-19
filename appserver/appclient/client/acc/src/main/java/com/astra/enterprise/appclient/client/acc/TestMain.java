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


package com.astra.enterprise.appclient.client.acc;

/**
 *
 * @author tjquinn
 */
public class TestMain {
    private static final String JAR_CLIENT_NAME = "there/myClient.jar";
    private static final String DIR_CLIENT_NAME = "here/myClient";
    private static final String USER_VALUE = "joe-the-user";
    private static final String PASSWORDFILE_NAME = "topSecret.stuff";

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try {
            final AgentArguments agentArgs = AgentArguments.newInstance(
                    "mode=acscript" + ",client=jar=" + JAR_CLIENT_NAME + ",arg=-textauth" + ",arg=-user,arg=" + USER_VALUE);
            CommandLaunchInfo.newInstance(agentArgs);
        } catch (UserError ex) {
            System.err.println(ex.getLocalizedMessage());
            
        }
    }

}

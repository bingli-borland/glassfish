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


import java.io.File;
import java.net.URL;
import org.junit.Ignore;
import static org.junit.Assert.*;

import java.util.Arrays;
import java.util.List;
import com.astra.enterprise.appclient.client.acc.CommandLaunchInfo.ClientLaunchType;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

/**
 *
 * @author tjquinn
 */
public class CommandLaunchInfoTest {

    private static final String FIRST_ACC_ARG = "first arg";
    private static final String SECOND_ACC_ARG = "second=arg";

    private static final String JAR_CLIENT_NAME = "there/myClient.jar";
    private static final String DIR_CLIENT_NAME = "here/myClient";
    private static final String USER_VALUE = "joe-the-user";
    private static final String PASSWORDFILE_PATH = "/topSecret.stuff";
    
    private static final List<String> expectedCommandArgs = Arrays.asList(FIRST_ACC_ARG, SECOND_ACC_ARG);

    public CommandLaunchInfoTest() {
    }

    @BeforeClass
    public static void setUpClass() throws Exception {
    }

    @AfterClass
    public static void tearDownClass() throws Exception {
    }

    @Test
    public void testA() throws Exception, UserError {

        final AgentArguments agentArgs = AgentArguments.newInstance(
                "mode=acscript" +
                ",client=jar=" + JAR_CLIENT_NAME +
                ",arg=-textauth" +
                ",arg=-user,arg=" + USER_VALUE);
        CommandLaunchInfo info = CommandLaunchInfo.newInstance(agentArgs);
        assertEquals("wrong client type", ClientLaunchType.JAR, info.getClientLaunchType());
        assertEquals("wrong client name", JAR_CLIENT_NAME, info.getClientName());

    }

    @Test
    public void testB() throws Exception, UserError {
        URL testFileURL = getClass().getResource(PASSWORDFILE_PATH);
        assertNotNull("test file URL came back null", testFileURL);
        File testFile = new File(testFileURL.toURI());
        final AgentArguments agentArgs = AgentArguments.newInstance(
                "mode=acscript" +
                ",client=dir=" + DIR_CLIENT_NAME +
                ",arg=-passwordfile,arg=" + testFile.getAbsolutePath() +
                ",arg=-noappinvoke");
        CommandLaunchInfo info = CommandLaunchInfo.newInstance(agentArgs);

        assertEquals("wrong client type", ClientLaunchType.DIR, info.getClientLaunchType());
        assertEquals("wrong client name", DIR_CLIENT_NAME, info.getClientName());
    }

}

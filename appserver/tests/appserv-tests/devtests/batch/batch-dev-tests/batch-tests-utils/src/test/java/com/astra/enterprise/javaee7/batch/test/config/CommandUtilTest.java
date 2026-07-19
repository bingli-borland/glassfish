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


package com.astra.enterprise.javaee7.batch.test.config;

import java.util.*;

import static org.junit.Assert.*;

import com.astra.enterprise.javaee7.batch.test.util.CommandUtil;
import org.junit.Test;

public class CommandUtilTest {

    @Test
    public void basicTest() {
        assertTrue(true);
    }

    @Test
    public void runCommand() {
        List<String> result = CommandUtil.getInstance().executeCommandAndGetAsList("ls", "-l").result();
        for (String line : result)
            System.out.println(line);
        assertTrue(true);
    }

    @Test
    public void runCommandWithPipe() {
        CommandUtil cmdUtil = CommandUtil.getInstance().executeCommandAndGetAsList("als", "-l | wc");

        assertTrue(!cmdUtil.ranOK());
    }
}

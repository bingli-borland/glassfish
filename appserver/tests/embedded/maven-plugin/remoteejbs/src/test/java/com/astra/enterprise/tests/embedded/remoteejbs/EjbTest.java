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


package com.astra.enterprise.tests.embedded.remoteejbs;

import com.astra.enterprise.tests.embedded.remoteejbs.*;
import org.junit.Assert;
import org.junit.Test;

import javax.naming.InitialContext;

/**
 * @author bhavanishankar@dev.java.net
 */

public class EjbTest {

    @Test
    public void testTimer() throws Exception {
        try {
            InitialContext ic = new InitialContext();
            TimerRemote ejb = 
                    (TimerRemote) ic.lookup("java:global/remoteejbs/TimerEjb");
            System.out.println("Looked up [" + ejb + "]");
            ejb.createTimer();
            System.out.println("createTimer called");
            Thread.sleep(4000);
            boolean result = ejb.verifyTimer();
            System.out.println("EJB timer called: " + result);
            Assert.assertTrue(result);
            System.err.println("TimerEJB successful.");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

}

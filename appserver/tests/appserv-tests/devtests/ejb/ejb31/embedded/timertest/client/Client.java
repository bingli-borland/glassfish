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


package com.acme;

import com.astra.enterprise.tests.ejb.timertest.SimpleEjb;

import java.util.Map;
import java.util.HashMap;
import javax.ejb.*;
import javax.ejb.embeddable.EJBContainer;
import javax.naming.Context;
import javax.naming.NamingException;

import com.sun.ejte.ccl.reporter.SimpleReporterAdapter;

public class Client {

    private static SimpleReporterAdapter stat =
        new SimpleReporterAdapter("appserv-tests");

    private static String appName;

    public static void main(String[] s) {
        appName = s[0];
        System.err.println(".......... Testing module: " + appName);
        stat.addDescription(appName);
        Client t = new Client();
        try {
            t.test(appName, 1);
        } catch (Exception e) {
            stat.addStatus("EJB embedded with timertest 1", stat.FAIL);
            e.printStackTrace();
        }
        System.err.println("------------------------");
        if (s.length == 2 && s[1].equals("false")) {
            System.err.println("-------This part of the test will fail if ran against Full Profile ------------");
            try {
                t.test(appName, 2);
            } catch (Exception e) {
                stat.addStatus("EJB embedded with timertest 2", stat.FAIL);
                e.printStackTrace();
            }
            System.err.println("------------------------");
        } else {
            System.err.println("-------Do not run 2nd time until timer app reload is fixed ------------");
        }
        stat.printSummary(appName + "ID");
        System.exit(0);
    }

    private void test(String module, int id) {

        EJBContainer c = EJBContainer.createEJBContainer();
        // ok now let's look up the EJB...
        Context ic = c.getContext();
        try {
            System.err.println("Looking up EJB...");
            SimpleEjb ejb = (SimpleEjb) ic.lookup("java:global/" + module + "/SimpleEjb");
            System.err.println("Invoking EJB...");
            ejb.createTimer();
            Thread.sleep(8000);
            boolean result = ejb.verifyTimer();
            System.err.println("EJB timer called: " + result);
            if (!result)
                throw new Exception ("EJB timer was NOT called for 1 or 2 timers");

            stat.addStatus("EJB embedded with timertest" + id, stat.PASS);
        } catch (Exception e) {
            stat.addStatus("EJB embedded with timertest" + id, stat.FAIL);
            System.err.println("ERROR calling EJB:");
            e.printStackTrace();
        } finally {
            c.close();
        }
        System.err.println("Done calling EJB");
    }

}

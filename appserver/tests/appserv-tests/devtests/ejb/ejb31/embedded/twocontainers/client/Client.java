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

import com.astra.enterprise.tests.ejb.sample.SimpleEjb;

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
        stat.addDescription(appName);
        Client t = new Client();
        try {
            t.test();
            t.test();
        } catch (Exception e) {
            e.printStackTrace();
        }
        stat.printSummary(appName + "ID");
        System.exit(0);

    }

    private void test() {

        Map<String, Object> p = new HashMap<String, Object>();
        p.put(EJBContainer.MODULES, "sample");

        EJBContainer c = EJBContainer.createEJBContainer(p);
        // ok now let's look up the EJB...
        Context ic = c.getContext();
        try {
            System.err.println("Looking up EJB...");
            SimpleEjb ejb = (SimpleEjb) ic.lookup("java:global/sample/SimpleEjb");
            System.err.println("Invoking EJB...");
            int count = ejb.testJPA();
            if (count == 1) {
                System.err.println("1st call returned 1");
            } else {
                throw new Exception("ERROR: 1st call returned " + count);
            }
            count = ejb.testJPA();
            if (count == 2) {
                System.err.println("2nd call returned 2");
            } else {
                throw new Exception("ERROR: 2nd call returned " + count);
            }

            stat.addStatus("EJB 2container embedded with JPA", stat.PASS);
        } catch (Exception e) {
            stat.addStatus("EJB 2container embedded with JPA", stat.FAIL);
            System.err.println("ERROR running test:");
            e.printStackTrace();
        } finally {
            try {
                c.close();
            } catch (Exception e) {
                stat.addStatus("EJB 2container embedded close container", stat.FAIL);
                System.err.println("ERROR Closing container:");
                e.printStackTrace();
            }
        }
        System.err.println("..........FINISHED test");
    }
}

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
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            t.testError();
        } catch (Exception e) {
            e.printStackTrace();
        }

        stat.printSummary(appName + "ID");
    }

    private void testError() {

        Map<String, Object> p = new HashMap<String, Object>();
        p.put(EJBContainer.MODULES, new String[] {"sample", "foo", "bar"});

        System.err.println("-----------------------");
        System.err.println("-----------------------");
        try {
            System.err.println("===> Requesting wrong set of modules....");
            EJBContainer c = EJBContainer.createEJBContainer(p);
            System.err.println("==> ERROR - Did NOT get an exception");
            stat.addStatus("create container with errors in MODULES", stat.FAIL);
        } catch (EJBException e) {
            String msg = e.getMessage();
            System.err.println("==> Caught expected: " + msg);
            stat.addStatus("create container with errors in MODULES", stat.PASS);
        }
        System.err.println("-----------------------");
        System.err.println("-----------------------");

        p = new HashMap<String, Object>();
        p.put(EJBContainer.PROVIDER, "foo");
        System.err.println("-----------------------");
        System.err.println("-----------------------");
        try {
            System.err.println("==> Creating container with a wrong provider...");
            EJBContainer c1 = EJBContainer.createEJBContainer(p);
            if (c1 != null) {
                stat.addStatus("create container with a wrong provider", stat.FAIL);
                System.err.println("==> ERROR: Created container with a wrong provider...");
            } else {
                stat.addStatus("create container with a wrong provider", stat.PASS);
            }
        } catch (EJBException e) { 
            System.err.println("==> Caught expected: " + e.getMessage());
            stat.addStatus("create container with a wrong provider", stat.PASS);
        }
        System.err.println("-----------------------");
        System.err.println("-----------------------");

    }

    private void test() {

        Map<String, Object> p = new HashMap<String, Object>();
        p.put(EJBContainer.MODULES, "sample");
        System.err.println("-----------------------");
        System.err.println("-----------------------");

        EJBContainer c = EJBContainer.createEJBContainer(p);
        // ok now let's look up the EJB...
        Context ic = c.getContext();
        try {
            System.err.println("Looking up EJB...");
            SimpleEjb ejb = (SimpleEjb) ic.lookup("java:global/sample/SimpleEjb");
            System.err.println("Invoking EJB...");
            System.err.println("EJB said: " + ejb.saySomething());
            System.err.println("JPA call returned: " + ejb.testJPA());

            stat.addStatus("EJB embedded with JPA", stat.PASS);
        } catch (Exception e) {
            stat.addStatus("EJB embedded with JPA", stat.FAIL);
            System.err.println("==> ERROR calling EJB:");
            e.printStackTrace();
        }
        System.err.println("Done calling EJB");
        System.err.println("-----------------------");
        System.err.println("-----------------------");

        try {
            System.err.println("==> Creating another container without closing...");
            EJBContainer c0 = EJBContainer.createEJBContainer();
            if (c0 != null) {
                stat.addStatus("create container without closing the current", stat.FAIL);
                System.err.println("==> ERROR: Created another container without closing the current...");
            }
        } catch (EJBException e) { 
            System.err.println("==> Caught expected: " + e.getMessage());
            stat.addStatus("create container without closing the current", stat.PASS);
        }
        System.err.println("-----------------------");
        System.err.println("-----------------------");

        System.err.println("==> Closing container ...");
        try {
            c.close();
            stat.addStatus("EJB embedded close container", stat.PASS);
        } catch (Exception e) {
            stat.addStatus("EJB embedded close container", stat.FAIL);
            System.err.println("==> ERROR Closing container:");
            e.printStackTrace();
        }
        System.err.println("==> Done Closing container");
        System.err.println("-----------------------");
        System.err.println("-----------------------");

        System.err.println("==> Creating container after closing the previous...");
        try {
            c = EJBContainer.createEJBContainer(p);
            c.close();
            stat.addStatus("EJB embedded create 2nd container", stat.PASS);
        } catch (Exception e) {
            stat.addStatus("EJB embedded create 2nd container", stat.FAIL);
            System.err.println("==> ERROR in the 2nd container:");
            e.printStackTrace();
        }

        System.err.println("..........FINISHED Embedded test");
        System.err.println("-----------------------");
        System.err.println("-----------------------");
    }
}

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

import javax.ejb.*;
import javax.annotation.*;

import javax.naming.InitialContext;

import javax.management.j2ee.ManagementHome;
import javax.management.j2ee.Management;
import javax.rmi.PortableRemoteObject;

import com.sun.ejte.ccl.reporter.SimpleReporterAdapter;

public class Client {

    private static SimpleReporterAdapter stat = 
        new SimpleReporterAdapter("appserv-tests");

    private static String appName;

    public static void main(String args[]) {

        appName = args[0]; 
        stat.addDescription(appName);
        Client client = new Client(args);       
        client.doTest();	
        stat.printSummary(appName + "ID");
    }

    public Client(String[] args) {}

    public void doTest() {

        try {

            Hello bean = (Hello) new InitialContext().lookup("java:global/" + appName + "/SFSB!com.acme.Hello");
            System.out.println("SFSB test : " + bean.test());

            Hello1 bean1 = (Hello1) new InitialContext().lookup("java:global/" + appName + "/SFSB1!com.acme.Hello1");
            System.out.println("SFSB1 test : " + bean1.test());

            Hello2 bean2 = (Hello2) new InitialContext().lookup("java:global/" + appName + "/SFSB2!com.acme.Hello2");
            System.out.println("SFSB2 test : " + bean2.test());

            stat.addStatus("local main", stat.PASS);

        } catch (Exception e) {
            stat.addStatus("local main", stat.FAIL);
            e.printStackTrace();
        }
    }

}

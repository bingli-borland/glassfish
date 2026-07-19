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

import com.acme.Hello;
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

	    // Ensure that MEJB is registered under all three of its JNDI names
	    System.out.println("Looking up MEJB Homes");
	    ManagementHome mh1Obj = (ManagementHome) new InitialContext().lookup("ejb/mgmt/MEJB");
	    ManagementHome mh2Obj = (ManagementHome) new InitialContext().lookup("java:global/mejb/MEJBBean");
	    ManagementHome mh3Obj = (ManagementHome) new InitialContext().lookup("java:global/mejb/MEJBBean!javax.management.j2ee.ManagementHome");
        addStatus("mejb relative lookup", (mh1Obj != null));
        addStatus("mejb global lookup", (mh2Obj != null));
        addStatus("mejb global lookup with explicit ManagedHome interface", (mh3Obj != null));

	    Hello hello = (Hello) new InitialContext().lookup("java:global/" + appName + "/SingletonBean");
        String response = hello.hello();
        addStatus("Singleton bean response", response.equals("hello, world!\n"));

	    try {
    		hello.testError();
            addStatus("Expected EJBException from Singleton.testError()", false);
	    	throw new RuntimeException("Expected EJBException");
	    } catch(EJBException e) {
            addStatus("Expected EJBException from Singleton.testError()", true);
	    }

        String injectionStatus = hello.testInjection();
        System.out.println("Injection tests in server response"+ injectionStatus);
        addStatus("Testing Injection in EJB Singleton" , injectionStatus.trim().equals(""));

	} catch(Exception e) {
	    stat.addStatus("local main", stat.DID_NOT_RUN);
	    e.printStackTrace();
	}
    }

    private void addStatus(String message, boolean result){
            stat.addStatus(message, (result ? stat.PASS: stat.FAIL));
    }


}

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


package com.sun.devtest.client;

//import com.sun.mod1.SingletonBean;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import javax.ejb.*;
import javax.ejb.embeddable.EJBContainer;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import com.sun.ejte.ccl.reporter.SimpleReporterAdapter;
import com.astra.enterprise.devtest.ejb31.singleton.servlet.RemoteInitTracker;

public class Client {


	private static String[] EXPECTED_ORDER = new String[] {
		"com.astra.enterprise.devtest.ejb31.singleton.servlet.InitOrderTrackerBean",
		"com.astra.enterprise.devtest.ejb31.singleton.mod1.BeanA_Mod1",
		"com.astra.enterprise.devtest.ejb31.singleton.mod1.RootBean_Mod1",
		"com.astra.enterprise.devtest.ejb31.singleton.mod2.BeanA_Mod2",
		"com.astra.enterprise.devtest.ejb31.singleton.mod2.RootBean_Mod2"
	};

    private static SimpleReporterAdapter stat =
        new SimpleReporterAdapter("appserv-tests");

    private static String appName;

    RemoteInitTracker tracker;

    public static void main(String[] args) {
        appName = args[0];
        stat.addDescription(appName);
        Client t = new Client();
        t.test();
        stat.printSummary(appName + "ID");
    }

    private void test() {
	try {
 
		String lookupName = "java:global/ejb-ejb31-singleton-threemodulesApp/ejb-ejb31-singleton-threemodules-ejb/InitOrderTrackerBean!com.astra.enterprise.devtest.ejb31.singleton.servlet.RemoteInitTracker";
		System.out.println("*****************************************************");
		System.out.println("*** " + lookupName + " ***");
		System.out.println("*****************************************************");
		tracker = (RemoteInitTracker) new InitialContext().lookup(lookupName);
	    
		List<String> actualList = tracker.getInitializedNames();
		boolean result = actualList.size() == EXPECTED_ORDER.length;
		for (int i=0; i<EXPECTED_ORDER.length; i++) {
			if (! EXPECTED_ORDER[i].equals(actualList.get(i))) {
				result = false;
			}
		}
System.out.println(actualList);
        	stat.addStatus("EJB singleton-three-module-dependency",
			(result ? stat.PASS : stat.FAIL));
	} catch (Throwable th) {
		th.printStackTrace();
        	stat.addStatus("EJB singleton-three-module-dependency", stat.FAIL);
	}
    }

}

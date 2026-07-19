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


package com.astra.enterprise.jacc.test.mr8;

import java.security.Principal;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.annotation.security.DeclareRoles;
import javax.annotation.security.RolesAllowed;

import javax.ejb.SessionContext;
import javax.ejb.Stateful;

@DeclareRoles({"javaUsers"})

@Stateful
public class HelloStatefulEJB implements HelloStateful {
	@Resource
	private SessionContext ctx;

	@PostConstruct
	public void postConstruction() {
		System.out.println("In HelloStatefulEJB::postConstruction()");
	}

	public String hello(String name) {
		System.out.println("In HelloStatefulEJB::hello('"+name+"')");
		String principalName = "NONE";
        String principalType = "UNKNOWN";
		Principal p = ctx.getCallerPrincipal();
		if (p != null) {
	        principalName = p.getName();
	        principalType = p.getClass().getName();
		}
		String result = principalName + " is " + principalType;
		System.out.println("Caller Principal: " + result);
		return result;
	}

	public boolean inRole(String roleName) {
		System.out.println("In HelloStatefulEJB::inRole('"+roleName+"')");
		//try {
			boolean result = ctx.isCallerInRole(roleName); 
			System.out.println("In HelloStatefulEJB::inRole('"+roleName+"') - " + result);
			return result;
		//}
		//catch (Exception exc) {
		//	System.out.println("In HelloStatefulEJB - Exception: " + exc.toString());
		//	exc.printStackTrace();
		//	return false;
		//}
	}

	@RolesAllowed({"javaUsers"})
	public void methodAuthUser() {
    	System.out.println("In HelloStatefulEJB::methodAuthUser()");
    }

	@RolesAllowed({"**"})
	public void methodAnyAuthUser() {
    	System.out.println("In HelloStatefulEJB::methodAnyAuthUser()");
    }
}

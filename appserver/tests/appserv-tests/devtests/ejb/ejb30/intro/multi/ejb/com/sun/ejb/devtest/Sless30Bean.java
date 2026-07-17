/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.sun.ejb.devtest;

import javax.annotation.PostConstruct;

import javax.ejb.Stateless;
import javax.ejb.EJB;

@Stateless
public class Sless30Bean
    implements Sless30 {

    boolean ejbCreateCalled = false;

    public void ejbCreate() {
        this.ejbCreateCalled = true;
    }


    @PostConstruct
    private void myPostConstruct() {
    }

    public String sayHello() {
	return "Hello";
    }

    public boolean wasEjbCreateCalled() {
	return ejbCreateCalled;
    }

}

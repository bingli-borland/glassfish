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


package com.tests;

//Simple TestBean to test CDI. 
//This bean implements Serializable as it needs to be placed into a Stateful Bean
@javax.annotation.ManagedBean
public class TestManagedBean {
    boolean postConstructCalled = false;

    public static final String TOSTRING = "TestManagedBean";

    // A Managed Bean needs to have a no-arg constructor
    public TestManagedBean() {
    }

    @javax.annotation.PostConstruct
    public void init() {
        System.out.println("In ManagedBean:: PostConstruct");
        postConstructCalled = true;
    }

    @Tester
    public void foo() {
        System.out.println("foo called");
    }

    public boolean testPostConstructCalled() {
        return this.postConstructCalled;
    }

    @Override
    public String toString() {
        return TestManagedBean.TOSTRING;
    }

}

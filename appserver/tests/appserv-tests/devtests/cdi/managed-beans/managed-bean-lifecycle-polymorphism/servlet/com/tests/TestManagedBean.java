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


@javax.annotation.ManagedBean
public class TestManagedBean {

    public static final String TOSTRING = "TestManagedBean";

    protected int postConstructCount = 0;

    protected int preDestroyCount = 0;

    protected String postConstructMessage = "";

    protected String preDestroyMessage = "";

    @javax.annotation.PostConstruct
    public void init() {
        postConstructCount++;
        postConstructMessage += TOSTRING + "#PostConstruct";
        System.out.println(postConstructMessage);
    }

    @javax.annotation.PreDestroy
    public void destroy() {
        preDestroyCount++;
        preDestroyMessage += TOSTRING + "#PreDestroy";
        System.out.println(preDestroyMessage);
    }

    @Tester
    public void foo() {
        System.out.println(toString() + "#foo called");
    }

    public boolean testPostConstructCalled() {
        return (postConstructCount > 0);
    }

    public int getPostConstructCount() {
        return postConstructCount;
    }

    public int getPreDestroyCount() {
        return preDestroyCount;
    }

    public String getPostConstructMessage() {
        return postConstructMessage;
    }
    
    public String getPreDestroyMessage() {
        return preDestroyMessage;
    }

    @Override
    public String toString() {
        return TOSTRING;
    }

}

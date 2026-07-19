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

@javax.enterprise.inject.Alternative
@javax.annotation.ManagedBean
public class TestManagedBeanExtension extends TestManagedBean {

    public static final String TOSTRING_EXT = "TestManagedBeanExtension";

    @javax.annotation.PostConstruct
    public void init() {
        postConstructCount++;
        postConstructMessage += TOSTRING_EXT + "#PostConstruct";
        System.out.println(postConstructMessage);
    }

    @javax.annotation.PreDestroy
    public void destroy() {
        preDestroyCount++;
        preDestroyMessage += TOSTRING_EXT + "#PreDestroy";
        System.out.println(preDestroyMessage);
    }

    
    @Override
    public String toString() {
        return TOSTRING_EXT;
    }

}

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

import java.io.Serializable;

import javax.enterprise.context.SessionScoped;


@SessionScoped
public class TestBeanWARImpl implements TestBean, Serializable {
    @Override
    public void m1() {
        System.out.println("TestBean::m1");
    }

}

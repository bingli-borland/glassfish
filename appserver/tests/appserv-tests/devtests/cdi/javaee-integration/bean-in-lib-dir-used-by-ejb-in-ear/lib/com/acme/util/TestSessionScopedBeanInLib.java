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


package com.acme.util;

import java.io.Serializable;

import javax.enterprise.context.SessionScoped;

@SessionScoped
public class TestSessionScopedBeanInLib implements Serializable{
    public void m1(){
        System.out.println("TestSessionScopedBeanInLib:m1");
    }

}

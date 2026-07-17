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


package com.sun.s1peqe.selfmanagement.tmonitor.event;

public class GaugeLow implements com.sun.s1peqe.selfmanagement.tmonitor.event.GaugeLowMBean {
                                                                                                                              
    public GaugeLow() {}
                                                                                                                              
    public double getValue() {
                                                                                                                              
        return this.value;
    }
                                                                                                                              
    private double value = 1;
}


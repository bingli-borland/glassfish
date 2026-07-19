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


package com.sun.s1peqe.selfmanagement.tmonitor.event;

public class GaugeHigh implements com.sun.s1peqe.selfmanagement.tmonitor.event.GaugeHighMBean {
                                                                                                                              
    public GaugeHigh() {}
                                                                                                                              
    public double getValue() {
                                                                                                                              
        return this.value;
    }
                                                                                                                              
    private double value = 10;
}


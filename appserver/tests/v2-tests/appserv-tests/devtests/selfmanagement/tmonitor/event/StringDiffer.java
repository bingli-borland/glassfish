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

public class StringDiffer implements com.sun.s1peqe.selfmanagement.tmonitor.event.StringDifferMBean {
                                                                                                                              
    public StringDiffer() {}
                                                                                                                              
    public String getValue() {
                                                                                                                              
        return this.value;
    }
                                                                                                                              
    private String value = "condensation";
}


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


package com.sun.enterprise.admin.util.proxy;

/**
 * Represents state of a call. 
 */
public class CallState {
    public static final CallState IN_PROCESS = new CallState("Processing");
    public static final CallState FAILED = new CallState("Failed");
    public static final CallState SUCCESS = new CallState("Success");

    private String callState;

    /** Create a new instance of CallState */
    private CallState() {
    }

    private CallState(String state) {
        callState = state;
    }

    public boolean isFinished() {
        return (this != IN_PROCESS);
    }

    public boolean isSuccess() {
        return (this == SUCCESS);
    }

    public boolean isFailed() {
        return (this == FAILED);
    }

    public String toString() {
        return callState;
    }
}

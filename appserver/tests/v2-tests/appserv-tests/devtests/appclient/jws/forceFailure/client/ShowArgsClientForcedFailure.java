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


package com.sun.s1asdev.deployment.appclient.jws.forcefailure.client;

import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Vector;

/**
 *
 * @author tjquinn
 */
public class ShowArgsClientForcedFailure {
    
    
    /** Creates a new instance of ShowArgsClient */
    public ShowArgsClientForcedFailure() {
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        throw new RuntimeException("Forced error to test exit status from JWS");
    }
}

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


package com.sun.enterprise.glassfish.bootstrap;

/**
 * Tag Main to get the manifest file
 */
public class ASMain {

    /*
     * Most of the code in this file has been moved to MainHelper
     *and  ASMainOSGi
     */

    public static void main(final String args[]) throws Exception {
        GlassFishMain.main(args);
    }

}

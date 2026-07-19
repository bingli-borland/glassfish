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


package com.sun.enterprise.deployment.web;

    /** I represent the information about how the web application's data should be protected.
    ** @author Danny Coward
    */
public interface UserDataConstraint {
    public static String NONE_TRANSPORT = "NONE";
    public static String INTEGRAL_TRANSPORT = "INTEGRAL";
    public static String CONFIDENTIAL_TRANSPORT = "CONFIDENTIAL";
    // JACC specific
    public static String CLEAR = "CLEAR";
    public String getDescription();
    public void setDescription(String description);
    
    public String getTransportGuarantee();
    public String[] getUnacceptableTransportGuarantees();
    public void setTransportGuarantee(String transportGuarantee);
}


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


package com.sun.enterprise.security.auth;

import java.rmi.*;

/**
 * This remote interface enables the deployment tool to query the
 * details of the Privilege.
 * @author Harish Prabandham
 */
public interface Privilege extends java.io.Serializable {
    /**
     * Returns the name of the name of the Privilege.
     * @return The name of the name of the Privilege.
     */
    public String getName();
}




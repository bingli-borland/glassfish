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


package com.sun.enterprise.deployment.types;

/**
 *
 * @author  dochez
 * @version 
 */
public interface NamedInformation {

        public void setDescription(String description);
        public String getDescription();
        
        public void setName(String name);
        public String getName();        
}


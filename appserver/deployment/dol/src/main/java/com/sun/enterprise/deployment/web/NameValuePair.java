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


package com.sun.enterprise.deployment.web;

public interface NameValuePair {

    public String getName();
    public void setName(String name);
    public String getValue();
    public void setValue(String value);
    public String getDescription();
    public void setDescription(String description);
    
}

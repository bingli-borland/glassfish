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

public interface LocalizedContentDescriptor {
    public String getLocale();
    public void setLocale(String locale);
    
    public String getUrl();
    public void setUrl(String url);
}

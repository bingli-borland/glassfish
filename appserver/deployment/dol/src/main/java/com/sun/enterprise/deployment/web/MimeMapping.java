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

 /** For the mime Mapping table. Objects exhibiting this interface represent
 * a mapping between a file extension and a mime type. */
public interface MimeMapping {
    
    public String getExtension();
    public void setExtension(String extension);
    public String getMimeType();
    public void setMimeType(String mimeType);

}

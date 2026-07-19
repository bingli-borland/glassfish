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

/**
 * Objects exhibiting this interface represent a multipart-config for a servlet.
 *
 * @author Shing Wai Chan
 */

public interface MultipartConfig {

    public String getLocation();
    public void setLocation(String location);

    public Long getMaxFileSize();
    public void setMaxFileSize(Long maxFileSize);

    public Long getMaxRequestSize();
    public void setMaxRequestSize(Long maxRequestSize);

    public Integer getFileSizeThreshold();
    public void setFileSizeThreshold(Integer fileSizeThreshold);
}

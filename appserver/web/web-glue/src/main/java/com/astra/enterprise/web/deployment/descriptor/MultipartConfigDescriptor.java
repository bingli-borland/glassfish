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


package com.astra.enterprise.web.deployment.descriptor;

import com.sun.enterprise.deployment.web.MultipartConfig;
import com.astra.enterprise.deployment.common.Descriptor;

/**
 * This represents the multipart-config resided in web.xml.
 *
 * @author Shing Wai Chan
 */

public class MultipartConfigDescriptor extends Descriptor implements MultipartConfig {
    private String location = null;
    private Long maxFileSize = null;
    private Long maxRequestSize = null;
    private Integer fileSizeThreshold = null;

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Long getMaxFileSize() {
        return maxFileSize;
    }

    public void setMaxFileSize(Long maxFileSize) {
        this.maxFileSize = maxFileSize;
    }

    public Long getMaxRequestSize() {
        return maxRequestSize;
    }

    public void setMaxRequestSize(Long maxRequestSize) {
        this.maxRequestSize = maxRequestSize;
    }

    public Integer getFileSizeThreshold() {
        return fileSizeThreshold;
    }

    public void setFileSizeThreshold(Integer fileSizeThreshold) {
        this.fileSizeThreshold = fileSizeThreshold;
    }

    public void print(StringBuffer toStringBuffer) {
        if (location != null) {
            toStringBuffer.append("\n multipart location ").append(location);
        }
        toStringBuffer.append("\n multipart maxFileSize ").append(maxFileSize);
        toStringBuffer.append("\n multipart maxRequestSize ").append(maxRequestSize);
        toStringBuffer.append("\n multipart fileSizeThreshold ").append(fileSizeThreshold);
    }
}

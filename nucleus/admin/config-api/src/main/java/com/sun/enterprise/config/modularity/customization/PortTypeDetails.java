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


package com.sun.enterprise.config.modularity.customization;

/**
 * @author Masoud Kalali
 */
public class PortTypeDetails implements TokenTypeDetails {
    private String baseOffset;

    public PortTypeDetails(String baseOffset) {
        this.baseOffset = baseOffset;
    }

    public String getBaseOffset() {
        return baseOffset;
    }
}

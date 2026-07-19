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


package com.sun.s1asdev.custom.resource;

public class CustomResourceJavaBean implements java.io.Serializable {

    private String property;

    public CustomResourceJavaBean() {
    }

    public void setProperty(String property) {
        this.property = property;
    }

    public String getProperty() {

        return property;
    }
    public String toString() {
        return property;
    }
}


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


package com.astra.enterprise.internal.embedded.grizzly;

import com.astra.enterprise.internal.embedded.ContainerBuilder;

import java.util.Properties;

/**
 * 
 */
public abstract class GrizzlyInfo implements ContainerBuilder<GrizzlyContainer> {

    Properties props = new Properties();

    public void setProperty(String key, String value) {
        props.setProperty(key, value);
    }
    

}

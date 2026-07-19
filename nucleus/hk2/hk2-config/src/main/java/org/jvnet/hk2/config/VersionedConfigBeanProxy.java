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


package org.jvnet.hk2.config;


/**
 * @author Mahesh Kannan
 *
 */
public interface VersionedConfigBeanProxy
    extends ConfigBeanProxy {

    @Attribute(required = false, defaultValue = "0", dataType = int.class)
    public int getVersion();

}

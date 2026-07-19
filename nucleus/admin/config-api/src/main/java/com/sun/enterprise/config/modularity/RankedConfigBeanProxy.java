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


package com.sun.enterprise.config.modularity;

import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.ConfigBeanProxy;

/**
 * @author Masoud Kalali
 */
public interface RankedConfigBeanProxy extends ConfigBeanProxy {

    @Attribute(defaultValue = "0")
    String getRank();
    void setRank();

}

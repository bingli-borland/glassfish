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


package com.astra.enterprise.admin.rest.utils;

import java.io.Serializable;
import org.jvnet.hk2.config.ConfigModel;

import java.util.Comparator;

public class ConfigModelComparator implements Comparator<ConfigModel>, Serializable {
    @Override
    public int compare(ConfigModel o1, ConfigModel o2) {
        return o1.getTagName().compareTo(o2.getTagName());
    }
}

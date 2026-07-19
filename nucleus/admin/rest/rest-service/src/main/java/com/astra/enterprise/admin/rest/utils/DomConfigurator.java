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
import org.jvnet.hk2.config.Dom;

import java.util.Comparator;

public class DomConfigurator implements Comparator<Dom>, Serializable {

    @Override
    public int compare(Dom o1, Dom o2) {
        return o1.getImplementation().compareTo(o2.getImplementation());
    }
}

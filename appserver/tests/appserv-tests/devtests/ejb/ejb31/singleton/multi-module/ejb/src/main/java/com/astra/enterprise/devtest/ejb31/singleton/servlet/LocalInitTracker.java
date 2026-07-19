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


package com.astra.enterprise.devtest.ejb31.singleton.multimodule.servlet;

import javax.ejb.Local;
import java.util.Map;


@Local
public interface LocalInitTracker {
    
    public void add(String entry);

    public Map<String, Integer> getInitializedNames();
}

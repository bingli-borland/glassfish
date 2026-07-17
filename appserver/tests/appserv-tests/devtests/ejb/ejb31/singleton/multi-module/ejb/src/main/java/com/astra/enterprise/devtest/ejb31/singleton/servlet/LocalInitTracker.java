/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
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

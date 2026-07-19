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


package com.sun.enterprise.deployment.web;

import java.util.List;
import java.util.Set;
import javax.servlet.DispatcherType;

/** Servlet filter objects */
public interface ServletFilterMapping {

    public void setName(String name);
    public String getName();

    public void addDispatcher(String dispatcher);
    public Set<DispatcherType> getDispatchers();

    public void addURLPattern(String urlPattern);
    public List<String> getUrlPatterns();
    public void addServletName(String servletName);
    public List<String> getServletNames();
}

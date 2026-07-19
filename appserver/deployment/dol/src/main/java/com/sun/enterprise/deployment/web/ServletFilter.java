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

import java.util.Collection;
import java.util.Vector;

/** Servlet filter objects */
public interface ServletFilter {

    public void setName(String name);
    public String getName();

    public void setDisplayName(String name);
    public String getDisplayName();

    public void setDescription(String description);
    public String getDescription();

    public void setClassName(String name);
    public String getClassName();

    public void setInitializationParameters(Collection<InitializationParameter> c);
    public Vector getInitializationParameters();
    public void addInitializationParameter(InitializationParameter ref);
    public void removeInitializationParameter(InitializationParameter ref);

    public void setLargeIconUri(String largeIconUri);
    public String getLargeIconUri();

    public void setSmallIconUri(String smallIconUri);
    public String getSmallIconUri();

    public void setAsyncSupported(Boolean asyncSupported);
    public Boolean isAsyncSupported();
}

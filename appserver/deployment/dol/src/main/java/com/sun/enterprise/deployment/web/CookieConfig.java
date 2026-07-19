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

/**
 * Objects exhibiting this interface represent a cookie-config for a servlet.
 *
 * @author Shing Wai Chan
 */

public interface CookieConfig {
    public String getName();
    public void setName(String name);

    public String getDomain();
    public void setDomain(String domain);

    public String getPath();
    public void setPath(String path); 

    public String getComment();
    public void setComment(String comment);

    public boolean isHttpOnly();
    public void setHttpOnly(boolean httpOnly);

    public boolean isSecure();
    public void setSecure(boolean secure);

    public int getMaxAge();
    public void setMaxAge(int maxAge);
}

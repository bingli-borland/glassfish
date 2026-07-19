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

import java.util.Set;
import javax.servlet.SessionTrackingMode;

/**
 * Objects exhibiting this interface represent a session-config for a servlet.
 *
 * @author Shing Wai Chan
 */

public interface SessionConfig {
    public int getSessionTimeout();
    public void setSessionTimeout(int sessionTimeout);

    public CookieConfig getCookieConfig();
    public void setCookieConfig(CookieConfig cookieConfig);

    public void addTrackingMode(String trackingMode);
    public void removeTrackingMode(String trackingMode);
    public Set<SessionTrackingMode> getTrackingModes();
}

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


package com.astra.enterprise.web.ha.authenticator;

import java.io.Serializable;

/**
 * @author Shing Wai Chan
 */
public class HASessionData implements Serializable {
    private String sessionId = null;

    private String contextPath = null;

    public HASessionData(String sessionId, String contextPath) {
        this.sessionId = sessionId;
        this.contextPath = contextPath;
    }

    public String getSessionId() {
        return sessionId;
    }

    public String getContextPath() {
        return contextPath;
    }

    @Override
    public int hashCode() {
        int hc = 0;
        if (sessionId != null) {
            hc = sessionId.hashCode() << 4;
        }
        if (contextPath != null) {
            hc = contextPath.hashCode();
        }
        return hc;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof HASessionData)) {
            return false;
        }

        HASessionData other = (HASessionData)obj;
        return equals(sessionId, other.sessionId) && equals(contextPath, other.contextPath);
    }

    private boolean equals(String s1, String s2) {
        return (s1 == null && s2 == null) || (s1 != null && s1.equals(s2));
    }
}

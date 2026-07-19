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


package org.apache.catalina.deploy;

/**
 * Class representing a servlet mapping containing multiple URL patterns.
 * See Servlet 2.5, SRV.18.0.3 ("Multiple Occurrences of Servlet Mappings")
 * for details.
 */
public class ServletMap {
    String servletName;
    String[] urlPatterns = new String[0];
    
    public void setServletName(String name) {
        servletName = name;
    }

    public void addURLPattern(String pattern) {
        String[] results = new String[urlPatterns.length + 1];
        System.arraycopy(urlPatterns, 0, results, 0, urlPatterns.length);
        results[urlPatterns.length] = pattern;
        urlPatterns = results;
    }

    public String getServletName() {
        return servletName;
    }
        
    public String[] getURLPatterns() {
        return urlPatterns;
    }
}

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

    /** I am an interface representing the API to an object
    ** which represents the information about a web resource collection. 
    ** @author Danny Coward
    */

public interface WebResourceCollection extends WebDescriptor {

    public Set<String> getUrlPatterns();
    public void addUrlPattern(String urlPattern);

    public Set<String> getHttpMethods();
    public void addHttpMethod(String httpMethod);
    public String[] getHttpMethodsAsArray();

    public Set<String> getHttpMethodOmissions();
    public void addHttpMethodOmission(String httpMethodOmission);
    public String[] getHttpMethodOmissionsAsArray();
}

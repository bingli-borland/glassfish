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


package com.sun.enterprise.tools.verifier.tests.web;
import java.util.*;
import com.sun.enterprise.deployment.*;
import com.sun.enterprise.deployment.web.SecurityConstraint;
import com.sun.enterprise.deployment.web.WebResourceCollection;

public class URLPatternUniqueInSecurityConstraints extends URLPatternUnique{ 
    protected Collection getUrlPatterns(WebBundleDescriptor descriptor) {
        ArrayList<Object>patterns=new ArrayList<Object>();
        for (Enumeration e=descriptor.getSecurityConstraints(); e.hasMoreElements();){
            for (WebResourceCollection c :  ((SecurityConstraint) e.nextElement()).getWebResourceCollections()) {
                for (String s : c.getUrlPatterns()) {
                    patterns.add(s);
                }
            }
        }
	return patterns;
    }
}

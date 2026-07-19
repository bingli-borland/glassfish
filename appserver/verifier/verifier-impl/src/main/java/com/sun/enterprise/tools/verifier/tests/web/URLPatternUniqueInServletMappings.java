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

import java.util.Iterator;
public class URLPatternUniqueInServletMappings extends URLPatternUnique{ 
    protected Collection getUrlPatterns(WebBundleDescriptor descriptor) {
	ArrayList patterns=new ArrayList();
        for(Iterator iter=descriptor.getWebComponentDescriptors().iterator();
                iter.hasNext();
                    patterns.addAll(((WebComponentDescriptor)iter.next()).getUrlPatternsSet()));
	return patterns;
    }
}

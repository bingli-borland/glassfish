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


package com.sun.enterprise.container.common.impl.util;

import org.jvnet.hk2.annotations.Service;
import com.astra.enterprise.api.naming.ComponentNamingUtil;

@Service
public class ComponentNamingUtilImpl
    implements ComponentNamingUtil {

    public String composeInternalGlobalJavaAppName(String appName, String origJavaAppName) {


        String internalGlobalJavaAppName = "__internal_java_app_for_app_client__" +
                appName + "__" + origJavaAppName;

        return internalGlobalJavaAppName;
        
    }
}

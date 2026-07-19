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


package com.astra.enterprise.resourcebase.resources.naming;

import com.astra.enterprise.api.naming.JNDIBinding;


/**
 * resource binding for application scoped resource
 * @author Jagadish Ramu
 *
 */
public class ApplicationScopedResourceBinding implements JNDIBinding {

    private String name;
    private Object value;
    public ApplicationScopedResourceBinding(String name, Object value){
        if(!(name.contains(ResourceNamingService.JAVA_APP_SCOPE_PREFIX)
                /*|| name.contains(ResourceNamingService.JAVA_GLOBAL_SCOPE_PREFIX)*/)){
            name = ResourceNamingService.JAVA_APP_SCOPE_PREFIX + name;
        }
        this.name = name;
        this.value = value;
    }
    public String getName() {
        return name;
    }

    public Object getValue() {
        return value;
    }
}

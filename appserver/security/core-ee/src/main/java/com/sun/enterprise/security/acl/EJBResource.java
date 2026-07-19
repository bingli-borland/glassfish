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


package com.sun.enterprise.security.acl;


import java.lang.reflect.Method;

/**
 * An EJB resource.
 * @author Harish Prabandham
 */
public class EJBResource extends Resource {

    public EJBResource(String app, Method method) {
        super(app,method.getDeclaringClass().getName(), method.toString());
    }

    public boolean equals(Object obj) {
        if(obj == this)
            return true;
        
        if ((obj == null) || (obj.getClass() != getClass()))
            return false;
        
        Resource r = (Resource) obj;
        
        return getApplication().equals(r.getApplication()) &&
            getMethod().equals(r.getMethod()) &&
            getName().equals(r.getName());
    }
    
    public boolean implies(Resource resource) {
        return equals(resource);
    }
}

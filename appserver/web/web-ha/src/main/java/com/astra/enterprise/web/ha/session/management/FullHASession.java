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


/*
 * FullHASession.java
 *
 * Created on October 3, 2002, 3:15 PM
 */

package com.astra.enterprise.web.ha.session.management;

import java.io.Serializable;

import org.apache.catalina.Manager;

/**
 *
 * @author  lwhite
 * @author  Rajiv Mordani
 */
public class FullHASession extends BaseHASession {
    
    /**
     * Creates a new instance of FullHASession
     * @param manager 
     */
    public FullHASession(Manager manager) {
        super(manager);
    }
    
    /**
     * always return true for isDirty()
     * this type of session is always dirty
     */
    public boolean isDirty() {
        return true;
    }

    /** 
     * this is deliberately a no-op
     * store framework calls this method
     * so it must be there but must not have
     * any effect
     * @param isDirty
     */ 
    public void setDirty(boolean isDirty) {
    }
    
    public void removeAttribute(String name) {
        super.removeAttribute(name);
        setDirty(true);
    }

    public void setAttribute(String name, Object value) {
        super.setAttribute(name, value);
        setDirty(true);
    }

    public Object getAttribute(String name) {
        setDirty(true);
        return super.getAttribute(name);
    }                
}

/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


/*
 * ModifiedAttributeSessionFactory.java
 *
 * Created on October 3, 2002, 3:59 PM
 */

package com.astra.enterprise.web.ha.session.management;

import org.apache.catalina.Manager;
import org.apache.catalina.Session;

/**
 *
 * @author  lwhite
 * @author Rajiv Mordani
 */
public class ModifiedAttributeSessionFactory implements SessionFactory {
    
    /** Creates a new instance of ModifiedAttributeSessionFactory */
    public ModifiedAttributeSessionFactory() {
    }
    
    /** 
     * create a new session 
     * @param mgr
     */        
    public Session createSession(Manager mgr) {
        return new ModifiedAttributeHASession(mgr);
    }    
    
}

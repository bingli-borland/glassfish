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
 * WebEventPersistentManager.java
 *
 * Created on November 18, 2005, 4:44 PM
 *
 */

package com.astra.enterprise.web.ha.session.management;

import org.apache.catalina.Session;

/**
 *
 * @author Larry White
 */
public interface WebEventPersistentManager {
    
    public void doValveSave(Session session);
    
}

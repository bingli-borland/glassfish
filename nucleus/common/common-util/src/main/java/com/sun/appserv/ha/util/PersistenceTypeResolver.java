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
 * PersistenceTypeResolver.java
 *
 * Created on November 15, 2006, 11:40 AM
 *
 */

package com.sun.appserv.ha.util;

/**
 *
 * @author lwhite
 */
public interface PersistenceTypeResolver {
    
    public String resolvePersistenceType(String persistenceType);
    
}

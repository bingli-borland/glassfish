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
 * UuidGenerator.java
 *
 * Created on October 14, 2002, 3:41 PM
 */

package com.sun.enterprise.util.uuid;

public interface UuidGenerator {
    
    public String generateUuid();
    public String generateUuid(Object obj);
    
}

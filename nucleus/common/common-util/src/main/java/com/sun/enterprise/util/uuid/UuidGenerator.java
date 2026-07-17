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
 * UuidGenerator.java
 *
 * Created on October 14, 2002, 3:41 PM
 */

package com.sun.enterprise.util.uuid;

public interface UuidGenerator {
    
    public String generateUuid();
    public String generateUuid(Object obj);
    
}

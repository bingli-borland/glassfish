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
 * UuidGeneratorImpl.java
 *
 * Created on October 15, 2002, 9:39 AM
 */

package com.sun.enterprise.util.uuid;

public class UuidGeneratorImpl implements UuidGenerator {
    
    /** Creates a new instance of UuidGeneratorImpl */
    public UuidGeneratorImpl() {
    }
    
    public String generateUuid() {
        return UuidUtil.generateUuid();
    }
    
    public String generateUuid(Object obj) {
        return UuidUtil.generateUuid(obj);
    }
    
}

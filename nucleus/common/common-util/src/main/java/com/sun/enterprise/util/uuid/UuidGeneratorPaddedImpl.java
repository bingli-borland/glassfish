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
 * UuidGeneratorPaddedImpl.java
 *
 * Created on May 26, 2005, 11:54 AM
 */

package com.sun.enterprise.util.uuid;

/**
 *
 * @author  lwhite
 */
public class UuidGeneratorPaddedImpl implements UuidGenerator {
    
    /** Creates a new instance of UuidGeneratorPaddedImpl */
    public UuidGeneratorPaddedImpl() {
    }
    
    public String generateUuid() {
        return UuidUtilPadded.generateUuid();
    }
    
    public String generateUuid(Object obj) {
        return UuidUtilPadded.generateUuid(obj, UuidUtilPadded.DESIRED_UUID_LENGTH);
    }    
    
}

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


package com.sun.enterprise.util;

/**
 *
 * @author martinmares
 */
public class BooleanUtils {
    
    /** If given {@code Boolean} is {@code null} then returns {@code false}
     * otherwise returns given {@code Boolean}
     */
    public static boolean nvl(Boolean value) {
        return value == null ? false : value;
    }
    
}

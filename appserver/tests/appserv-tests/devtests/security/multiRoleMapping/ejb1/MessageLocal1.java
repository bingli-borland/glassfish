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


package com.sun.s1asdev.security.simpleMultiRoleMapping.ejb1;

import javax.ejb.Local;

/**
 * This is the business interface for Message enterprise bean.
 */
@Local
public interface MessageLocal1 {
    String getMessage();
    
}

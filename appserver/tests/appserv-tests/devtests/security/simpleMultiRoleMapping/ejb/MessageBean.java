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


package com.sun.s1asdev.security.simpleMultiRoleMapping.ejb;

import javax.annotation.security.RolesAllowed;
import javax.ejb.Local;
import javax.ejb.Stateless;

@Stateless
@Local({MessageLocal.class})
public class MessageBean implements MessageLocal {
    
    @RolesAllowed("ejbrole")
    public String getMessage() {
        return "Hello from ejb";
    }
    
}

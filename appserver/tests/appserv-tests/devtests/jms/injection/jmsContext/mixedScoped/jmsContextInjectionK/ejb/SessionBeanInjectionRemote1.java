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


package com.astra.enterprise.test.jms.injection.ejb;

import javax.ejb.Remote;

/**
 *
 * @author JIGWANG
 */
@Remote
public interface SessionBeanInjectionRemote1 {
    public static final String RemoteJNDIName =  SessionBeanInjection1.class.getSimpleName() + "/remote1";

    public Boolean sendMessage(String text);
    
}

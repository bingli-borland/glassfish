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


package com.astra.enterprise.test.jms.defaultcf.ejb;

import javax.ejb.Remote;

/**
 *
 * @author LILIZHAO
 */
@Remote
public interface SessionBeanDefaultRemote {
    public static final String RemoteJNDIName =  SessionBeanDefault.class.getSimpleName() + "/remote";

    public void sendMessage(String text);
    
    public boolean checkMessage(String text);
}

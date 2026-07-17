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
 * @author LILIZHAO
 */
@Remote
public interface InterceptorInjectionRemote {
    public static final String RemoteJNDIName =  InterceptorInjection.class.getSimpleName() + "/remote";

    public void sendMessage(String text);
    
    public boolean checkMessageAndScoped(String text);
}

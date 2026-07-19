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


package com.oracle.cdi.cases.devtests.multiejb2;

import java.util.List;

import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.enterprise.inject.spi.BeanManager;
import javax.inject.Inject;

/**
 * 
 * @author jwells
 */
@Stateless
@Remote(MultiBeansXmlEjb2.class)
public class InterceptedEjb2 implements MultiBeansXmlEjb2 {
    @SuppressWarnings("unused")
    @Inject
    private BeanManager manager;  // Forces this to be a CDI bean

    @RecordingInterceptor
    @Override
    public List<String> callMe(List<String> callerList) {
        callerList.add(CALL_ME2);
        return callerList;
    }
}

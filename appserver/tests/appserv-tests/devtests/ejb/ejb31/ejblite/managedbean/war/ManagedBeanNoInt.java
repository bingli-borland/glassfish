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


package com.acme;

import javax.annotation.*;


@ManagedBean("ManagedBeanNoInt")
public class ManagedBeanNoInt extends ManagedBeanSuper {

    static private int numInstances = 0;

    public int getNumInstances() {
	return numInstances;
    }

    @PostConstruct
    private void init() {
	numInstances++;
    }

    @PreDestroy
    private void destroy() {
    }

}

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


package com.astra.enterprise.test.authpropagation;

import javax.annotation.Resource;
import javax.ejb.Asynchronous;
import javax.ejb.LocalBean;
import javax.ejb.SessionContext;
import javax.ejb.Stateless;
import java.util.logging.Logger;

@Stateless
@LocalBean
public class Service {
    private static final Logger logger = Logger.getLogger(Service.class.getName());

    @Resource
    private SessionContext context;

    @Asynchronous
    public void exec() {
        logger.info("exec()[" + context.getCallerPrincipal() + "]:" + Thread.currentThread().getName());
    }
}

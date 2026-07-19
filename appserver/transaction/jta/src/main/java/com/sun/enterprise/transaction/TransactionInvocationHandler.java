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


package com.sun.enterprise.transaction;

import java.util.logging.Level;
import java.util.logging.Logger;

import com.sun.logging.LogDomains;
import com.sun.enterprise.transaction.api.JavaEETransactionManager;

import com.astra.enterprise.api.invocation.ComponentInvocation;
import com.astra.enterprise.api.invocation.ComponentInvocation.ComponentInvocationType;
import com.astra.enterprise.api.invocation.ComponentInvocationHandler;
import com.astra.enterprise.api.invocation.InvocationException;

import org.jvnet.hk2.annotations.Service;
import javax.inject.Inject;
import org.glassfish.hk2.api.PostConstruct;
import org.glassfish.hk2.api.ServiceLocator;

@Service
public class TransactionInvocationHandler implements ComponentInvocationHandler {

    private static Logger _logger = LogDomains.getLogger(
            TransactionInvocationHandler.class, LogDomains.JTA_LOGGER);

    @Inject private ServiceLocator habitat;

    private JavaEETransactionManager tm;

    /**
     * Dynamically init the reference. This avoids circular dependencies 
     * on injection: JavaEETransactionManager injects InvocationManager, which in
     * turn injects all ComponentInvocationHandler impls, i.e. instance of this class.
     * PostConstruct has a similar problem.
     */
    private void init() {
        if (tm == null ) {
            tm = habitat.getService(JavaEETransactionManager.class);
        }
    }

    public void beforePreInvoke(ComponentInvocationType invType,
            ComponentInvocation prevInv, ComponentInvocation newInv) throws InvocationException {
    }

    public void afterPreInvoke(ComponentInvocationType invType,
            ComponentInvocation prevInv, ComponentInvocation curInv) throws InvocationException {

        init();
        tm.preInvoke(prevInv);
    }

    public void beforePostInvoke(ComponentInvocationType invType,
            ComponentInvocation prevInv, ComponentInvocation curInv) throws InvocationException {
        init();
        tm.postInvoke(curInv, prevInv);
    }

    public void afterPostInvoke(ComponentInvocationType invType,
            ComponentInvocation prevInv, ComponentInvocation curInv) throws InvocationException {
    }
}

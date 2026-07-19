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


package com.astra.enterprise.weld.services;

import static javax.transaction.Status.*;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.transaction.Synchronization;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import org.glassfish.hk2.api.ServiceLocator;
import com.sun.enterprise.transaction.api.JavaEETransactionManager;
import org.jboss.weld.transaction.spi.TransactionServices;

public class TransactionServicesImpl implements TransactionServices {

    private JavaEETransactionManager transactionManager = null;

    public TransactionServicesImpl(ServiceLocator services) {
        transactionManager = services.getService(JavaEETransactionManager.class);
        if (transactionManager == null) {
            throw new RuntimeException("Unable to retrieve transaction mgr.");
        }
    }

    public boolean isTransactionActive() {
        try {
            int curStatus = transactionManager.getStatus();
            if ( curStatus == STATUS_ACTIVE ||
                  curStatus == STATUS_MARKED_ROLLBACK ||
                  curStatus == STATUS_PREPARED ||
                  curStatus == STATUS_UNKNOWN ||
                  curStatus == STATUS_PREPARING ||
                  curStatus == STATUS_COMMITTING ||
                  curStatus == STATUS_ROLLING_BACK ) {
                return true;
            } else {
                return false;
            }
        } catch (SystemException e) {
            throw new RuntimeException("Unable to determine transaction status", e);
        }
    }

    public void registerSynchronization(Synchronization observer) {
        try {
            transactionManager.registerSynchronization(observer);
        } catch (Exception e) {
            throw new RuntimeException("Unable to register synchronization " + observer + 
            " for current transaction", e);
        }
    }

    public UserTransaction getUserTransaction() {
        try {
            InitialContext c = new InitialContext();
            UserTransaction ut = (UserTransaction)c.lookup("java:comp/UserTransaction");
            return ut;
        } catch (NamingException e) {
            return null;
        }
    }

    public void cleanup() {}
}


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


package com.sun.enterprise.transaction.spi;

import javax.naming.NameNotFoundException;
import org.jvnet.hk2.annotations.Contract;

/**
 * TransactionOperationsManager interface to be used by various components
 * to perform notifications by UserTransaction instance.
 *
 * @author Marina Vatkina
 */
@Contract
public interface TransactionOperationsManager {
    /**
     * Called by the UserTransaction implementation to verify 
     * access to the UserTransaction methods.
     */
    boolean userTransactionMethodsAllowed();

    /**
     * Called by the UserTransaction lookup to verify 
     * access to the UserTransaction itself.
     */
    void userTransactionLookupAllowed() throws NameNotFoundException;

    /**
     * Called by the UserTransaction when transaction is started.
     */
    void doAfterUtxBegin();
}

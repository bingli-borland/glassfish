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


package com.astra.enterprise.concurrent.runtime;


import org.glassfish.enterprise.concurrent.spi.TransactionHandle;

import javax.transaction.Transaction;

public class TransactionHandleImpl implements TransactionHandle {

    private Transaction transaction;

    public TransactionHandleImpl(Transaction transaction) {
        this.transaction = transaction;
    }

    public Transaction getTransaction() {
        return transaction;
    }
}

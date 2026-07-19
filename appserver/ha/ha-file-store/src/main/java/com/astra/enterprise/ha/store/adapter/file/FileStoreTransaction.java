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


package com.astra.enterprise.ha.store.adapter.file;

import org.glassfish.ha.store.api.BackingStoreException;
import org.glassfish.ha.store.api.BackingStoreTransaction;

/**
 * @author Mahesh Kannan
 */
public class FileStoreTransaction
    implements BackingStoreTransaction {

    @Override
    public void commit() throws BackingStoreException {
        //For FileStore, store.save() immediately saves the data without checking for Tx.
        //So this method is a no op
    }
    
}

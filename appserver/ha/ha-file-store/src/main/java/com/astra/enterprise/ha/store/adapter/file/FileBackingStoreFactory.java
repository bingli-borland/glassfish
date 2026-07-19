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

import org.glassfish.ha.store.api.*;
import org.jvnet.hk2.annotations.Service;

import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author Mahesh Kannan
 */
@Service(name = "file")
public class FileBackingStoreFactory
        implements BackingStoreFactory {

    private static ThreadLocal<FileStoreTransaction> _current = new ThreadLocal<FileStoreTransaction>();

    private static ConcurrentHashMap<String, FileBackingStore> _stores
            = new ConcurrentHashMap<String, FileBackingStore>();


    static FileBackingStore getFileBackingStore(String storeName) {
        return _stores.get(storeName);
    }

    static void removemapping(String storeName) {
        _stores.remove(storeName);
    }

    @Override
    public <K extends Serializable, V extends Serializable> BackingStore<K, V> createBackingStore(
            BackingStoreConfiguration<K, V> conf)
                throws BackingStoreException {
        FileBackingStore<K, V> fs = new FileBackingStore<K, V>();
        fs.initialize(conf);
        fs.setFileBackingStoreFactory(this);
        _stores.put(conf.getStoreName(), fs);
        return fs;
    }

    @Override
    public BackingStoreTransaction createBackingStoreTransaction() {
        FileStoreTransaction tx = new FileStoreTransaction();
        _current.set(tx);
        return tx;
    }

    //package
    static final FileStoreTransaction getCurrent() {
        return _current.get();
    }
}

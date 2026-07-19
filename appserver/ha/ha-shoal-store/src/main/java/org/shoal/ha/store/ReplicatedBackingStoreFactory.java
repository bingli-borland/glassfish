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


package org.shoal.ha.store;


import org.glassfish.ha.store.api.*;
import org.jvnet.hk2.annotations.Service;
import org.shoal.adapter.store.ReplicatedBackingStore;
import org.shoal.adapter.store.StoreableReplicatedBackingStore;
import org.shoal.ha.mapper.KeyMapper;

import java.io.Serializable;
import java.util.Properties;

/**
 * @author Mahesh Kannan
 */
@Service(name="shoal-backing-store-factory")
public class ReplicatedBackingStoreFactory
    implements BackingStoreFactory {

    public ReplicatedBackingStoreFactory()  {
    }

    public ReplicatedBackingStoreFactory(Properties p)  {
    }

    @Override
    public <K extends Serializable, V extends Serializable> BackingStore<K, V> createBackingStore(BackingStoreConfiguration<K, V> conf)
            throws BackingStoreException {

        KeyMapper keyMapper = new AnLingXinKeyMapper(conf.getInstanceName(), conf.getClusterName());
        conf.getVendorSpecificSettings().put("key.mapper", keyMapper);
        
        Class<V> vClazz = conf.getValueClazz();
        if (Storeable.class.isAssignableFrom(vClazz)) {
            StoreableReplicatedBackingStore srbs = new StoreableReplicatedBackingStore();
            srbs.initialize(conf);
            return srbs;
        } else {
            ReplicatedBackingStore<K, V> bStore = new ReplicatedBackingStore<K, V>();
            bStore.initialize(conf);
            System.out.println("GlassFish2ShoalBackingStoreFactory:: CREATED an instance of: " + bStore.getClass().getName());
            return bStore;
        }
    }

    @Override
    public BackingStoreTransaction createBackingStoreTransaction() {
        return new BackingStoreTransaction() {
            @Override
            public void commit() throws BackingStoreException {
            }
        };
    }

}

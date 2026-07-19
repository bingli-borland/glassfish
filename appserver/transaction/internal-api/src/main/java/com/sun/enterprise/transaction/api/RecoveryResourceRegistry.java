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


package com.sun.enterprise.transaction.api;

import org.jvnet.hk2.annotations.Service;

import javax.inject.Singleton;

import java.util.*;

import com.sun.enterprise.transaction.spi.RecoveryResourceListener;
import com.sun.enterprise.transaction.spi.RecoveryEventListener;


/**
 * This is a registry class that keep the recoveryresource and event listeners.
 * A module will be able to use this singleton to register
 * its recoveryresource listeners and/or event listeners.
 *
 * @author Binod PG
 * @since 9.1
 */
@Service
@Singleton
public class RecoveryResourceRegistry  {

    private final static Set<RecoveryResourceListener> resourceListeners = 
            new HashSet<RecoveryResourceListener>();

    private final static Set<RecoveryEventListener> recoveryEventListeners = 
            new HashSet<RecoveryEventListener>();

    public RecoveryResourceRegistry() {
    }

    public void addListener(RecoveryResourceListener rrl) {
        resourceListeners.add(rrl);
    }

    public void addEventListener(RecoveryEventListener rrl) {
        recoveryEventListeners.add(rrl);
    }

    public Set<RecoveryResourceListener> getListeners() {
        return resourceListeners;
    }

    public Set<RecoveryEventListener> getEventListeners() {
        return recoveryEventListeners;
    }
}

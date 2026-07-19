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


package com.sun.enterprise.container.common.impl;

import com.sun.enterprise.transaction.api.SimpleResource;

import javax.persistence.EntityManager;
import javax.persistence.SynchronizationType;

/**
 * Wraps a physical entity manager so that we can carry synchronization type of it.
 * @author  Mitesh Meswani
 */
public class PhysicalEntityManagerWrapper implements SimpleResource {

    private EntityManager em;

    private SynchronizationType synchronizationType;

    public PhysicalEntityManagerWrapper(EntityManager em, SynchronizationType synchronizationType) {
        this.em = em;
        this.synchronizationType = synchronizationType;
    }


    /** The physical entity manager */
    public EntityManager getEM() {
        return em;
    }

    /**
     * SynchronizationType of the physical EM
     */
    public SynchronizationType getSynchronizationType() {
        return synchronizationType;
    }

    @Override
    public boolean isOpen() {
        return em.isOpen();
    }

    @Override
    public void close() {
        em.close();
    }

}

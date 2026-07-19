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


package com.astra.enterprise.admin.amxtest;

import com.sun.appserv.management.DomainRoot;
import com.sun.appserv.management.base.Util;
import com.sun.appserv.management.client.ConnectionSource;

import javax.management.ObjectName;
import java.util.Set;


/**
 Observes various things as tests are run.
 */
public final class Observer {
    private static Observer INSTANCE = null;

    private final RegistrationListener mListener;

    private final DomainRoot mDomainRoot;

    private Observer(final DomainRoot domainRoot) {
        mDomainRoot = domainRoot;

        final ConnectionSource connSource =
                Util.getExtra(domainRoot).getConnectionSource();

        try {
            mListener = RegistrationListener.createInstance("Observer",
                                                            connSource.getExistingMBeanServerConnection());
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static synchronized Observer
    create(final DomainRoot domainRoot) {
        if (INSTANCE == null) {
            INSTANCE = new Observer(domainRoot);
        } else {
            throw new IllegalArgumentException();
        }
        return INSTANCE;
    }

    public static Observer
    getInstance() {
        return INSTANCE;
    }

    public RegistrationListener
    getRegistrationListener() {
        return mListener;
    }

    public Set<ObjectName>
    getCurrentlyRegisteredAMX() {
        return mListener.getCurrentlyRegistered();
    }

    public void
    notifsLost() {
        mListener.notifsLost();
    }

}















/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.admin.amx.impl.j2ee;

import com.astra.enterprise.admin.amx.j2ee.EJB;

import javax.management.ObjectName;

/**
Parent type for the various EJB types.
 */
public abstract class EJBImplBase extends J2EEManagedObjectImplBase {

    public EJBImplBase(
            final ObjectName parentObjectName,
            final Metadata meta,
            final Class<? extends EJB> intf) {
        super(parentObjectName, meta, intf);
    }
}

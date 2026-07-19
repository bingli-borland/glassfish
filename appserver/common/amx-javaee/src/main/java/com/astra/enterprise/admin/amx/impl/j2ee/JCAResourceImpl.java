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


package com.astra.enterprise.admin.amx.impl.j2ee;

import com.astra.enterprise.admin.amx.j2ee.JCAResource;

import javax.management.ObjectName;

/**
 */
public final class JCAResourceImpl extends J2EEResourceImplBase {
    public static final Class<JCAResource> INTF = JCAResource.class;

    public JCAResourceImpl( final ObjectName parentObjectName, final Metadata meta)
    {
        super(parentObjectName, meta, INTF);
    }
}


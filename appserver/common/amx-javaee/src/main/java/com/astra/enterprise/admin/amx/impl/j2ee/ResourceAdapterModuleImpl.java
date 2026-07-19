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

import com.astra.enterprise.admin.amx.j2ee.ResourceAdapterModule;

import javax.management.ObjectName;
import com.astra.enterprise.admin.amx.j2ee.J2EETypes;

public final class ResourceAdapterModuleImpl extends J2EEModuleImplBase {
    public static final Class<ResourceAdapterModule> INTF = ResourceAdapterModule.class;

    public ResourceAdapterModuleImpl(
            final ObjectName parentObjectName, final Metadata meta) {
        super(parentObjectName, meta, INTF);
    }

    public String[] getresourceAdapters() {
        return getChildrenAsStrings( J2EETypes.RESOURCE_ADAPTER );
    }
}

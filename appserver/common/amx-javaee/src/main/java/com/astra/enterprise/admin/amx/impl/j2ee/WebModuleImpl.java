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

import com.astra.enterprise.admin.amx.j2ee.WebModule;

import javax.management.ObjectName;
import com.astra.enterprise.admin.amx.j2ee.J2EETypes;

/**
 */
public final class WebModuleImpl extends J2EEModuleImplBase // implements WebModule
{
    public static final Class<WebModule> INTF = WebModule.class;

    public WebModuleImpl(final ObjectName parentObjectName, final Metadata meta) {
        super(parentObjectName, meta, INTF);
    }
    
    public String[] getservlets() {
        return getChildrenAsStrings( J2EETypes.SERVLET );
    }
}


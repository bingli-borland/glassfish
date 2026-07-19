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

import java.util.Set;
import com.astra.enterprise.admin.amx.j2ee.J2EEApplication;
import static com.astra.enterprise.admin.amx.j2ee.J2EETypes.*;

import javax.management.ObjectName;
import com.astra.enterprise.admin.amx.util.SetUtil;

public final class J2EEApplicationImpl
        extends J2EEDeployedObjectImplBase {
    public static final Class<J2EEApplication> INTF = J2EEApplication.class;

    public J2EEApplicationImpl(
            final ObjectName parentObjectName, final Metadata meta) {
        super(parentObjectName, meta, INTF);
    }

    private static final Set<String> MODULE_TYPES	= SetUtil.newUnmodifiableStringSet(
        WEB_MODULE,
        EJB_MODULE,
        APP_CLIENT_MODULE,
        RESOURCE_ADAPTER_MODULE
    );

    public String[] getmodules() {
        return getChildrenAsStrings(MODULE_TYPES);
    }

    /** jsr77 StateManageable impl. */
    public boolean isstateManageable() {
        return true;
    }
}

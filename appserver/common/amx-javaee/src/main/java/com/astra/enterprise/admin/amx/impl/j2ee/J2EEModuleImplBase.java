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

import javax.management.MBeanServer;
import com.astra.enterprise.admin.amx.j2ee.J2EEModule;

import javax.management.ObjectName;
import com.astra.enterprise.admin.amx.core.Util;
import com.astra.enterprise.admin.amx.j2ee.J2EETypes;

/**
 */
public class J2EEModuleImplBase extends J2EEDeployedObjectImplBase {

    public J2EEModuleImplBase(
            final ObjectName parentObjectName,
            final Metadata meta,
            final Class<? extends J2EEModule> intf) {
        super(parentObjectName, meta, intf);
    }

    public String[] getjavaVMs() {
        return (getJ2EEServer().getjavaVMs());
    }

    /** jsr77 StateManageable impl. */
    public boolean isstateManageable() {
        return isStandAlone();
    }

    private boolean isStandAlone() {
        return j2eeType(getParent()).equals( J2EETypes.J2EE_APPLICATION );
    }
}



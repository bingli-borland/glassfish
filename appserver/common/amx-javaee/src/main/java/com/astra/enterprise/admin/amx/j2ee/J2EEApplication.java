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


package com.astra.enterprise.admin.amx.j2ee;

import com.astra.enterprise.admin.amx.annotation.ManagedAttribute;
import com.astra.enterprise.admin.amx.core.AMXMBeanMetadata;

@AMXMBeanMetadata(type = J2EETypes.J2EE_APPLICATION)
public interface J2EEApplication extends J2EEDeployedObject
{

    /**
    @return the ObjectNames of the modules, as Strings
    <p>
    Note that the Attribute name is case-sensitive
    "modules" as defined by JSR 77.
     */
    @ManagedAttribute
    public String[] getmodules();
}

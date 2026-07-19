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

@AMXMBeanMetadata(type = J2EETypes.EJB_MODULE)
public interface EJBModule extends J2EEModule
{

    /**
    Note that the Attribute name is case-sensitive
    "servlets" as defined by JSR 77.

    @return the ObjectNames of the ejbs, as Strings
     */
    @ManagedAttribute
    public String[] getejbs();
}

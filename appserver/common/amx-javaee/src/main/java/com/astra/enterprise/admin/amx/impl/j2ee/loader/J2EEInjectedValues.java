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


package com.astra.enterprise.admin.amx.impl.j2ee.loader;

import com.astra.enterprise.admin.amx.impl.util.InjectedValues;
import javax.inject.Inject;
import org.jvnet.hk2.annotations.Service;

import com.astra.enterprise.internal.data.ApplicationRegistry;
import com.sun.enterprise.deployment.archivist.ArchivistFactory;

/**
   Supplies the needed values for other classes such as MBeans that do not have access to
   the injection facilities.
 */
@Service
public final class J2EEInjectedValues extends InjectedValues
{
    @Inject
    private ApplicationRegistry mAppsRegistry;
    public ApplicationRegistry getApplicationRegistry() { return mAppsRegistry; }
    
    @Inject
    ArchivistFactory mArchivistFactory;
    public ArchivistFactory getArchivistFactory() { return mArchivistFactory; }

    public static synchronized J2EEInjectedValues getInstance()
    {
        return getDefaultServices().getService(J2EEInjectedValues.class);
    }
    
    public J2EEInjectedValues()
    {
    }
}
















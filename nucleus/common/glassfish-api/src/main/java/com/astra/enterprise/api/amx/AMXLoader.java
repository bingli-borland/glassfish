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


package com.astra.enterprise.api.amx;

import org.jvnet.hk2.annotations.Contract;

import javax.management.JMException;
import javax.management.MBeanServer;
import javax.management.ObjectName;

import org.glassfish.external.probe.provider.annotations.Probe;

import org.glassfish.external.amx.AMXGlassfish;

/**
    A loader of AMX MBeans.  Any module that wants automatic support for loading AMX MBeans
    should implement this contract, choosing an appropriate name.  The loader will be found
    and instantiated when AMX is loaded.
    @see AMXValues
 */
@Contract
@org.glassfish.external.arc.Taxonomy(stability = org.glassfish.external.arc.Stability.UNCOMMITTED)
public interface AMXLoader
{
    /** property prefix used by AMXLoader MBeans, name to be suffixed to it */
    public static String LOADER_PREFIX = AMXGlassfish.DEFAULT.amxSupportDomain() + ":type=amx-loader,name=";
    
    /**
    Loader a hierarchy of AMX MBeans, returning the ObjectName of the root
    of the hierarchy.
     */
    public ObjectName loadAMXMBeans();

    /**
     *
    Unload (unregister) AMX MBeans.
     */
    public void unloadAMXMBeans();

}


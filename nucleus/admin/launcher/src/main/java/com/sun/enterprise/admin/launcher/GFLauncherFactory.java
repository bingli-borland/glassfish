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


package com.sun.enterprise.admin.launcher;

import com.astra.enterprise.api.admin.RuntimeType;

/**
 *
 * @author bnevins
 */
public class GFLauncherFactory {

    /**
     * 
     * @param type The type of server to launch.
     * @return A launcher instance that can be used for launching the specified 
     * server type.
     * @throws com.sun.enterprise.admin.launcher.GFLauncherException 
     */
    public static GFLauncher getInstance(RuntimeType type) throws GFLauncherException
    {
        switch(type)
        {
            case DAS:
                return new GFDomainLauncher(
                        new GFLauncherInfo(RuntimeType.DAS));
            case EMBEDDED:
                return new GFEmbeddedLauncher(
                        new GFLauncherInfo(RuntimeType.EMBEDDED));

            case INSTANCE:
                return new GFInstanceLauncher(
                        new GFLauncherInfo(RuntimeType.INSTANCE));

            default:
                throw new GFLauncherException("Only domain, instance and embedded launching are currently supported.");
        }
    }
}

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


package com.sun.enterprise.admin.launcher;

import com.astra.enterprise.api.admin.RuntimeType;

/**
 *
 * @author bnevins
 */
public class AstraLauncherFactory {

    /**
     * 
     * @param type The type of server to launch.
     * @return A launcher instance that can be used for launching the specified 
     * server type.
     * @throws com.sun.enterprise.admin.launcher.AstraLauncherException 
     */
    public static AstraLauncher getInstance(RuntimeType type) throws AstraLauncherException
    {
        switch(type)
        {
            case DAS:
                return new AstraDomainLauncher(
                        new AstraLauncherInfo(RuntimeType.DAS));
            case EMBEDDED:
                return new AstraEmbeddedLauncher(
                        new AstraLauncherInfo(RuntimeType.EMBEDDED));

            case INSTANCE:
                return new AstraInstanceLauncher(
                        new AstraLauncherInfo(RuntimeType.INSTANCE));

            default:
                throw new AstraLauncherException("Only domain, instance and embedded launching are currently supported.");
        }
    }
}

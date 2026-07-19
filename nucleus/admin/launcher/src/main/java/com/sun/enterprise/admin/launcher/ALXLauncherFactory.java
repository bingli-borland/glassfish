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
public class ALXLauncherFactory {

    /**
     * 
     * @param type The type of server to launch.
     * @return A launcher instance that can be used for launching the specified 
     * server type.
     * @throws com.sun.enterprise.admin.launcher.ALXLauncherException 
     */
    public static ALXLauncher getInstance(RuntimeType type) throws ALXLauncherException
    {
        switch(type)
        {
            case DAS:
                return new ALXDomainLauncher(
                        new ALXLauncherInfo(RuntimeType.DAS));
            case EMBEDDED:
                return new ALXEmbeddedLauncher(
                        new ALXLauncherInfo(RuntimeType.EMBEDDED));

            case INSTANCE:
                return new ALXInstanceLauncher(
                        new ALXLauncherInfo(RuntimeType.INSTANCE));

            default:
                throw new ALXLauncherException("Only domain, instance and embedded launching are currently supported.");
        }
    }
}

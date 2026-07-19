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

import java.util.logging.Level;
import java.util.logging.Logger;
import com.astra.enterprise.api.admin.RuntimeType;

/**
 *
 * @author bnevins
 */
public class ALXLauncherMain {

    /**
     * JAVADOC IS PENDING FINAL API OF THE ARGS
     * @param args
     */
    public static void main(String[] args)
    {
        try {
            ALXLauncher launcher = ALXLauncherFactory.getInstance(RuntimeType.DAS);
            launcher.getInfo().addArgs(args);
            launcher.launch();
        }
        catch (ALXLauncherException ex) {
            ALXLauncherLogger.severe(ALXLauncherLogger.LAUNCH_FAILURE, ex);
        }
    }
}

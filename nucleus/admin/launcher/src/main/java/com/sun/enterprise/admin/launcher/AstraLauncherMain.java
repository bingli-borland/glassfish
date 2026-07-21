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
public class AstraLauncherMain {

    /**
     * JAVADOC IS PENDING FINAL API OF THE ARGS
     * @param args
     */
    public static void main(String[] args)
    {
        try {
            AstraLauncher launcher = AstraLauncherFactory.getInstance(RuntimeType.DAS);
            launcher.getInfo().addArgs(args);
            launcher.launch();
        }
        catch (AstraLauncherException ex) {
            AstraLauncherLogger.severe(AstraLauncherLogger.LAUNCH_FAILURE, ex);
        }
    }
}

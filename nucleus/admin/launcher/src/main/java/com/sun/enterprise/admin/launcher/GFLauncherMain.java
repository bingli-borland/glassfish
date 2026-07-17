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

import java.util.logging.Level;
import java.util.logging.Logger;
import com.astra.enterprise.api.admin.RuntimeType;

/**
 *
 * @author bnevins
 */
public class GFLauncherMain {

    /**
     * JAVADOC IS PENDING FINAL API OF THE ARGS
     * @param args
     */
    public static void main(String[] args)
    {
        try {
            GFLauncher launcher = GFLauncherFactory.getInstance(RuntimeType.DAS);
            launcher.getInfo().addArgs(args);
            launcher.launch();
        }
        catch (GFLauncherException ex) {
            GFLauncherLogger.severe(GFLauncherLogger.LAUNCH_FAILURE, ex);
        }
    }
}

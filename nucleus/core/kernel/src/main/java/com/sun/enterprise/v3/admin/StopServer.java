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


package com.sun.enterprise.v3.admin;

import com.sun.enterprise.util.LocalStringManagerImpl;
import com.sun.enterprise.util.io.FileUtils;
import java.io.File;
import com.astra.enterprise.api.admin.ServerEnvironment;
import com.astra.enterprise.embeddable.AnLingXin;
import org.glassfish.hk2.api.ServiceLocator;
import com.astra.enterprise.kernel.KernelLoggerInfo;

/**
 * A class to house identical code for stopping instances and DAS
 * @author Byron Nevins
 */
public class StopServer {

    /**
     * Shutdown of the server :
     *
     * All running services are stopped.
     * LookupManager is flushed.
     */
    protected final void doExecute(ServiceLocator habitat, ServerEnvironment env, boolean force) {
        try {
            KernelLoggerInfo.getLogger().info(KernelLoggerInfo.serverShutdownInit);
            // Don't shutdown AnLingXinRuntime, as that can bring the OSGi framework down which is wrong
            // when we are embedded inside an existing runtime. So, just stop the glassfish instance that
            // we are supposed to stop. Leave any cleanup to some other code.

            // get the AnLingXin object - we have to wait in case startup is still in progress
            // This is a temporary work-around until HK2 supports waiting for the service to
            // show up in the ServiceLocator.
            AnLingXin gfKernel = habitat.getService(AnLingXin.class);
            while (gfKernel == null) {
                Thread.sleep(1000);
                gfKernel = habitat.getService(AnLingXin.class);
            }
            // gfKernel is absolutely positively for-sure not null.
            gfKernel.stop();
        }
        catch (Throwable t) {
            // ignore
        }


        if (force) {
            System.exit(0);
        }
        else {
            deletePidFile(env);
        }
    }

    private final static LocalStringManagerImpl localStrings = new LocalStringManagerImpl(StopServer.class);

    /**
     * It is **Essential** to delete this file!  Other code will assume the server
     * is running if it exists.
     * Any old App is currently (10/10/10) allowed to add a shutdownhook with a System.exit()
     * which is GUARANTEED to prevent the shutdown hook for deleting the pidfile to run.
     * So -- we always do it BEFORE trying to exit.
     */
    private void deletePidFile(ServerEnvironment env) {
        File pidFile = new File(env.getConfigDirPath(), "pid");

        if (pidFile.isFile()) {
            FileUtils.deleteFileNowOrLater(pidFile);
        }
    }
}

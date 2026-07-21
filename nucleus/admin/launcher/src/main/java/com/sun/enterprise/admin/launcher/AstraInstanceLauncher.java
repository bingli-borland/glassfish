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

import com.sun.enterprise.universal.io.SmartFile;
import java.io.*;
import java.util.*;
import static com.sun.enterprise.util.SystemPropertyConstants.*;


/**
 *
 * @author bnevins
 */
class AstraInstanceLauncher extends AstraLauncher{

    AstraInstanceLauncher(AstraLauncherInfo info) {
        super(info);
    }
    
    @Override
    void internalLaunch() throws AstraLauncherException {
        try {
            launchInstance();
        }
        catch (AstraLauncherException ex) {
            throw ex;
        }
        catch (Exception ex) {
            throw new AstraLauncherException(ex);
        }
    }

    @Override
    List<File> getMainClasspath() throws AstraLauncherException {
        List<File> list = new ArrayList<File>();
        File dir = new File(getEnvProps().get(INSTALL_ROOT_PROPERTY),"modules");

        File bootjar = new File(dir, BOOTSTRAP_JAR);
        if (!bootjar.exists() && !isFakeLaunch())
            throw new AstraLauncherException("nobootjar", dir.getPath());

        if(bootjar.exists())
            list.add(SmartFile.sanitize(bootjar));

        return list;
    }

    @Override
    String getMainClass() throws AstraLauncherException {
        return MAIN_CLASS;
    }
    
    private static final String MAIN_CLASS = "com.sun.enterprise.glassfish.bootstrap.ASMain";
    private static final String BOOTSTRAP_JAR = "astra.jar";
}

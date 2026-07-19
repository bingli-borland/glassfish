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


package com.astra.enterprise.web.upgrade;

import java.io.File;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.sun.enterprise.util.io.FileUtils;
import com.astra.enterprise.api.admin.ServerEnvironment;
import com.astra.enterprise.api.admin.config.ConfigurationUpgrade;
import org.glassfish.hk2.api.PostConstruct;
import com.astra.enterprise.web.LogFacade;
import javax.inject.Inject;
import org.jvnet.hk2.annotations.Service;


/**
 * This class implements the contract for services want to perform some upgrade
 * on the application server configuration.
 *
 * @author Shing Wai Chan
 */
@Service(name="webConfigurationUpgrade")
public class WebConfigurationUpgrade implements ConfigurationUpgrade, PostConstruct {

    private static final Logger _logger = LogFacade.getLogger();

    @Inject
    private ServerEnvironment serverEnvironment;

    public void postConstruct() {
        removeSerializedSessions(serverEnvironment.getApplicationCompileJspPath());
    }

    private static void removeSerializedSessions(File dir) {
        File[] files = dir.listFiles();
        if (files != null) {
            for (File f : files) {
                if (f.isDirectory()) {
                    removeSerializedSessions(f);
                } else if (f.getName().endsWith("SESSIONS.ser")) {
                    if (!FileUtils.deleteFileMaybe(f)) {
                        _logger.log(Level.WARNING,
                                LogFacade.UNABLE_TO_DELETE,
                                f.toString());
                    }
                }

            }
        }
    }
}

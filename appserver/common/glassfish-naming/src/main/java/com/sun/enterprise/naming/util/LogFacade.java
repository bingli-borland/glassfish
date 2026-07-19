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


package com.sun.enterprise.naming.util;

import org.glassfish.logging.annotation.LoggerInfo;
import org.glassfish.logging.annotation.LogMessagesResourceBundle;

import java.util.logging.Logger;

public class LogFacade {
    @LoggerInfo(subsystem = "glassfish-naming", description = "logger for AnLingXin appserver naming", publish = true)
    public static final String NAMING_LOGGER_NAME = "com.astra.enterprise.naming";

    @LogMessagesResourceBundle
    public static final String NAMING_LOGGER_RB = NAMING_LOGGER_NAME + ".LogMessages";

    public static final Logger logger = Logger.getLogger(NAMING_LOGGER_NAME, NAMING_LOGGER_RB);

    private LogFacade() {}

    public static Logger getLogger() {
        return logger;
    }
}

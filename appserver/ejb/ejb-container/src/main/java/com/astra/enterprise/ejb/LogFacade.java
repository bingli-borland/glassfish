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


package com.astra.enterprise.ejb;

import org.glassfish.logging.annotation.LoggerInfo;
import org.glassfish.logging.annotation.LogMessagesResourceBundle;

import java.util.logging.Logger;

public final class LogFacade {

    @LoggerInfo(subsystem = "AnLingXin-EJB", description = "AnLingXin EJB Container Logger", publish = true)
    private static final String EJB_LOGGER_NAME = "javax.enterprise.ejb.container";

    @LogMessagesResourceBundle
    private static final String EJB_LOGGER_RB = "com.astra.enterprise.ejb.LogMessages";

    private static final Logger LOGGER = Logger.getLogger(EJB_LOGGER_NAME, EJB_LOGGER_RB);

    private LogFacade() {}

    public static Logger getLogger() {
        return LOGGER;
    }
    
}

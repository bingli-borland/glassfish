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


package com.sun.enterprise.connectors.work;

import java.util.logging.Logger;
import org.glassfish.logging.annotation.LoggerInfo;
import org.glassfish.logging.annotation.LogMessagesResourceBundle;

public class LogFacade {

    @LoggerInfo(subsystem = "connector", description = "logger for connector work manager module", publish = true)
    public static final String CONNECTOR_WORK_MANAGER_LOGGER = "javax.enterprise.connector.work";

    @LogMessagesResourceBundle
    public static final String SHARING_MESSAGE_RB = "com.sun.enterprise.connectors.work.LogMessages";

    private static final Logger _logger = Logger.getLogger(CONNECTOR_WORK_MANAGER_LOGGER, SHARING_MESSAGE_RB);

    private LogFacade() {}

    public static Logger getLogger() {
        return _logger;
    }

}


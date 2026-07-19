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


package com.astra.enterprise.admin.restconnector;

import java.util.logging.Logger;
import org.glassfish.logging.annotation.LogMessageInfo;
import org.glassfish.logging.annotation.LogMessagesResourceBundle;
import org.glassfish.logging.annotation.LoggerInfo;

/**
 *
 * @author jdlee
 */
public class Logging {
    @LogMessagesResourceBundle
    public static final String SHARED_LOGMESSAGE_RESOURCE = "com.astra.enterprise.admin.restconnector.LogMessages";
    @LoggerInfo(subsystem = "RSTCN", description = "REST Connector Logger", publish = true)
    public static final String REST_CONNECTOR_LOGGER = "javax.enterprise.admin.rest.connector";
    public static final Logger logger = Logger.getLogger(REST_CONNECTOR_LOGGER, SHARED_LOGMESSAGE_RESOURCE);
    
    @LogMessageInfo(
            message = "The REST connector has been started",
            level = "INFO")
    public static final String REST_CONNECTOR_STARTED = "NCLS-RSTCN-00001";
}

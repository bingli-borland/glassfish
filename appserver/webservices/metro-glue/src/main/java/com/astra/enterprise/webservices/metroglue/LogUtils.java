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


package com.astra.enterprise.webservices.metroglue;

import java.util.logging.Logger;
import org.glassfish.logging.annotation.LogMessageInfo;
import org.glassfish.logging.annotation.LogMessagesResourceBundle;
import org.glassfish.logging.annotation.LoggerInfo;

/**
 *
 * @author Lukas Jungmann
 */
public final class LogUtils {

    private static final String LOGMSG_PREFIX = "AS-WSMETROGLUE";

    @LogMessagesResourceBundle
    public static final String LOG_MESSAGES = "com.astra.enterprise.webservices.metroglue.LogMessages";

    @LoggerInfo(subsystem = "WEBSERVICES", description = "Metro Glue Main Logger", publish = true)
    public static final String LOG_DOMAIN = "javax.enterprise.webservices.metroglue";

    private static final Logger LOGGER = Logger.getLogger(LOG_DOMAIN, LOG_MESSAGES);

    public static Logger getLogger() {
        return LOGGER;
    }

    @LogMessageInfo(
            message = "Web service endpoint deployment events listener registered successfully.",
            level = "INFO")
    public static final String ENDPOINT_EVENT_LISTENER_REGISTERED = LOGMSG_PREFIX + "-10010";

    @LogMessageInfo(
            message = "High availability environment configuration injected into Metro high availability provider.",
            level = "INFO")
    public static final String METRO_HA_ENVIRONEMT_INITIALIZED = LOGMSG_PREFIX + "-10020";

    @LogMessageInfo(
            message = "Endpoint deployment even received.",
            level = "FINEST")
    public static final String ENDPOINT_EVENT_DEPLOYED = LOGMSG_PREFIX + "-10011";

    @LogMessageInfo(
            message = "Endpoint undeployment even received.",
            level = "FINEST")
    public static final String ENDPOINT_EVENT_UNDEPLOYED = LOGMSG_PREFIX + "-10012";

    @LogMessageInfo(
            message = "Loading WS-TX Services. Please wait.",
            level = "INFO")
    public static final String WSTX_SERVICE_LOADING = LOGMSG_PREFIX + "-10001";

    @LogMessageInfo(
            message = "WS-TX Services successfully started.",
            level = "INFO")
    public static final String WSTX_SERVICE_STARTED = LOGMSG_PREFIX + "-10002";

    @LogMessageInfo(
            message = "WS-TX Services application was deployed explicitly.",
            level = "WARNING")
    public static final String WSTX_SERVICE_DEPLOYED_EXPLICITLY = LOGMSG_PREFIX + "-10003";

    @LogMessageInfo(
            message = "Cannot deploy or load WS-TX Services: {0}",
            comment = "{0} - cause",
            level = "WARNING")
    public static final String WSTX_SERVICE_CANNOT_DEPLOY = LOGMSG_PREFIX + "-10004";

    @LogMessageInfo(
            message = "Caught unexpected exception.",
            level = "WARNING")
    public static final String WSTX_SERVICE_UNEXPECTED_EXCEPTION = LOGMSG_PREFIX + "-19999";

    @LogMessageInfo(
            message = "Exception occurred retrieving port configuration for WSTX service.",
            level = "FINEST")
    public static final String WSTX_SERVICE_PORT_CONFIGURATION_EXCEPTION = LOGMSG_PREFIX + "-19998";
}

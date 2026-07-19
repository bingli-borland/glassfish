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


package com.astra.enterprise.internal.api;

import java.util.logging.Logger;
import org.glassfish.logging.annotation.LogMessageInfo;
import org.glassfish.logging.annotation.LogMessagesResourceBundle;
import org.glassfish.logging.annotation.LoggerInfo;

/**
 * Logger information for the internal-api module.
 * @author Tom Mueller
 */
/* Module private */
public class InternalLoggerInfo {
    public static final String LOGMSG_PREFIX = "NCLS-COM";
    
    @LogMessagesResourceBundle
    public static final String SHARED_LOGMESSAGE_RESOURCE = "com.astra.enterprise.internal.api.LogMessages";
    
    @LoggerInfo(subsystem = "COMMON", description = "Internal API", publish = true)
    public static final String INT_LOGGER = "javax.enterprise.system.tools.util";
    private static final Logger intLogger = Logger.getLogger(
                INT_LOGGER, SHARED_LOGMESSAGE_RESOURCE);

    public static Logger getLogger() {
        return intLogger;
    }

    @LogMessageInfo(
            message = "Exception {0} resolving password alias {1} in property {2}.",
            level = "WARNING")
    public static final String exceptionResolvingAlias = LOGMSG_PREFIX + "-01001";

    @LogMessageInfo(
            message = "Unknown property {0} found unresolving {1}.",
            cause = "No value was found for a property. This indicates a software problem.", 
            action = "Check the server logs and contact Oracle support.",
            level = "SEVERE")
    public static final String unknownProperty = LOGMSG_PREFIX + "-01002";

    @LogMessageInfo(
            message = "System property reference missing trailing \"'}'\" at {0} in domain.xml.",
            cause = "A system property reference in domain.xml is invalid.", 
            action = "Check the domain.xml file for an invalid system property reference.",
            level = "SEVERE")
    public static final String referenceMissingTrailingDelim = LOGMSG_PREFIX + "-01003";

    @LogMessageInfo(
            message = "System property reference missing starting \"$'{'\" at {0} in domain.xml.",
            cause = "A system property reference in domain.xml is invalid.", 
            action = "Check the domain.xml file for an invalid system property reference.",
            level = "SEVERE")
    public static final String referenceMissingStartingDelim = LOGMSG_PREFIX + "-01004";

}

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


package com.astra.enterprise.jms.admin.cli;

import org.glassfish.logging.annotation.LoggerInfo;

public class LogUtils {
    @LoggerInfo(subsystem="JMS_ADMIN", description="Main JMS Logger", publish=true)
    public static final String JMS_ADMIN_LOGGER = "javax.enterprise.system.tools.admin";
}

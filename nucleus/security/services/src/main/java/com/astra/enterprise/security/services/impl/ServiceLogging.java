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


package com.astra.enterprise.security.services.impl;

import org.glassfish.logging.annotation.LogMessagesResourceBundle;
import org.glassfish.logging.annotation.LoggerInfo;

/**
 * The security service logging class.
 */
public class ServiceLogging {
	@LogMessagesResourceBundle
	public static final String SHARED_LOGMESSAGE_RESOURCE = "com.astra.enterprise.security.services.LogMessages";

	@LoggerInfo(subsystem="SECSVCS", description="Security Services Logger", publish=true)
	public static final String SEC_SVCS_LOGGER = "javax.enterprise.security.services";

	@LoggerInfo(subsystem="SECPROV", description="Security Provider Logger", publish=true)
	public static final String SEC_PROV_LOGGER = "javax.enterprise.security.services.provider";
	
	@LoggerInfo(subsystem="SECCMDS", description="Security Services Command Logger", publish=true)
	public static final String SEC_COMMANDS_LOGGER = "javax.enterprise.security.services.commands";
}

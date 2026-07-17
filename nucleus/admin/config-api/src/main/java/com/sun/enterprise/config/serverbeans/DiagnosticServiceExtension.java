/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.sun.enterprise.config.serverbeans;

import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Configured;

/**
 * Tag interface to extend the DiagnosticService configuration
 * Any implementation of this interface will be stored under the domain.xml
 * diagnostic-service element.
 *
 * @author Tony Vlatas
 */
@Configured
public interface DiagnosticServiceExtension extends ConfigBeanProxy {
}

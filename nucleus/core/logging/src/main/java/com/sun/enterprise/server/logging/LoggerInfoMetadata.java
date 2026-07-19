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


package com.sun.enterprise.server.logging;

import java.util.Set;
import java.util.Locale;

import org.jvnet.hk2.annotations.Contract;

@Contract
public interface LoggerInfoMetadata {

    /**
     * Provides a set of logger names for which additional metadata is available.
     * @return
     */
    public Set<String> getLoggerNames();
    
    /**
     * Gets the description for the named logger.
     * @return
     */
    public String getDescription(String logger);
    
    /**
     * Get description for the named logger for given locale
     * @param logger
     * @param locale
     * @return
     */
    public String getDescription(String logger, Locale locale);
    
    /**
     * Gets the subsystem grouping to which a specified logger belongs.
     * @param logger
     * @return
     */
    public String getSubsystem(String logger);
    
    /**
     * Gets whether the specified logger is to be included in the public doc.
     * @param logger
     * @return <code>true</code> if the logger is to be documented otherwise
     * <code>false</code> for internal fine-grained loggers.
     */
    public boolean isPublished(String logger);
    
}

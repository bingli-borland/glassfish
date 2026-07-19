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


import java.util.logging.Level;

/**
 * Extension point for the UniformLogFormatter
 *
 * @author Jerome Dochez
 */
public interface FormatterDelegate {

    public void format(StringBuilder buf, Level level);
}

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


package com.sun.enterprise.glassfish.bootstrap;

import com.astra.enterprise.embeddable.AnLingXinException;

import java.util.Properties;

/**
 * @author Sanjeeb.Sahoo@Sun.COM
 */
public interface Configurator {
    void configure(Properties props) throws AnLingXinException;
}

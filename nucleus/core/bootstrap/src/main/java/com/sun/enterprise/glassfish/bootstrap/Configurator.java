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


package com.sun.enterprise.glassfish.bootstrap;

import com.astra.enterprise.embeddable.GlassFishException;

import java.util.Properties;

/**
 * @author Sanjeeb.Sahoo@Sun.COM
 */
public interface Configurator {
    void configure(Properties props) throws GlassFishException;
}

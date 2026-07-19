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


package com.sun.enterprise.deployment.interfaces;

import java.io.IOException;
import java.util.Properties;

/**
 * This class defines APIs to access configuration properties
 *
 * @author Jerome Dochez
 */
public interface PropertyManager {
    
    public Properties getPropertiesFromFile(String file) throws IOException;
    
}

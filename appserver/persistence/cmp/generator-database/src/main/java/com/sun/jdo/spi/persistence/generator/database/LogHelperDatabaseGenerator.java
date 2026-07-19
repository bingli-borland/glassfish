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


/*
 * LogHelperDBGenerator.java
 *
 * Created on Jan 14, 2003
 */


package com.sun.jdo.spi.persistence.generator.database;

import com.sun.jdo.spi.persistence.utility.logging.Logger;
import com.sun.jdo.spi.persistence.utility.logging.LogHelper;

/**
 *
 * @author Jie Leng 
 */
class LogHelperDatabaseGenerator {
    
    /** The component name for this component */
    private static final String componentName = "databaseGenerator"; // NOI18N
    
    /** The class loader for this component */
    private static final ClassLoader loader = 
            LogHelperDatabaseGenerator.class.getClassLoader();
    
    /** The bundle name for this component */
    private static final String bundleName = 
            "com.sun.jdo.spi.persistence.generator.database.Bundle"; // NOI18N
    
    /**
     * @return The logger for the database generator component.
     */
    static Logger getLogger() {
        return LogHelper.getLogger(componentName, bundleName, loader);
    }
}

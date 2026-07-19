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


package com.sun.jdo.spi.persistence.support.sqlstore.query;

import com.sun.jdo.spi.persistence.utility.logging.Logger;
import com.sun.jdo.spi.persistence.utility.logging.LogHelper;

/**
 *
 * @author  Michael Bouschen
 */
public class LogHelperQueryExecute {
    
    /** The component name for this component
     */
    protected static final String componentName = "query.execute"; // NOI18N
    
    /** The class loader for this component
     */
    protected static final ClassLoader loader = 
        LogHelperQueryExecute.class.getClassLoader();
    
    /** The bundle name for this component
     */
    protected static final String bundleName = 
        "com.sun.jdo.spi.persistence.support.sqlstore.query.Bundle"; // NOI18N
    
    /** Return the logger for the sqlstore component
     */
    public static Logger getLogger() {
        return LogHelper.getLogger (componentName, bundleName, loader);
    }

}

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


package com.sun.jdo.spi.persistence.support.sqlstore;

import com.sun.jdo.spi.persistence.utility.logging.Logger;
import com.sun.jdo.spi.persistence.utility.logging.LogHelper;

/**
 *
 * @author  Craig Russell
 * @version 1.0
 */
public class LogHelperTransaction {
    
    /** The component name for this component
     */
    protected static final String componentName = "transaction"; //NOI18N
    
    /** The class loader for this component
     */
    protected static final ClassLoader loader = LogHelperTransaction.class.getClassLoader();
    
    /** The bundle name for this component
     */
    //Resolve : Should we share bundles between various logers in this directory ?
    protected static final String bundleName = "com.sun.jdo.spi.persistence.support.sqlstore.Bundle"; //NOI18N
    
    /** Return the logger for the sqlstore component
     */
    public static Logger getLogger() {
        return LogHelper.getLogger (componentName, bundleName, loader);
    }

}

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


package com.sun.jdo.spi.persistence.support.ejb.ejbc;

import com.sun.jdo.spi.persistence.utility.logging.Logger;
import com.sun.jdo.spi.persistence.utility.logging.LogHelper;

/**
 *
 * @author  Piali Nag
 */
public class LogHelperEJBCompiler {
    
    /** The component name for this component
     */
    protected static final String componentName = "codegen.ejb"; // NOI18N
    
    /** The class loader for this component
     */
    protected static final ClassLoader loader = 
        LogHelperEJBCompiler.class.getClassLoader();
    
    /** The bundle name for this component
     */
    protected static final String bundleName = 
        "com.sun.jdo.spi.persistence.support.ejb.ejbc.Bundle"; // NOI18N
    
    /** Return the logger for the ejbc component
     */
    public static Logger getLogger() {
        return LogHelper.getLogger (componentName, bundleName, loader);
    }

}

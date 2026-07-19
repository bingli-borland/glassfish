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


package com.sun.jdo.spi.persistence.support.ejb.cmp;

import com.sun.jdo.spi.persistence.utility.logging.Logger;
import com.sun.jdo.spi.persistence.utility.logging.LogHelper;

/**
 *
 * @author  Craig Russell
 * @version 1.0
 */
public class LogHelperEntityLifecycle {
    
    /** The component name for this component
     */
    protected static final String componentName = "javax.enterprise.system.container.ejb.entity.lifecycle"; //NOI18N
    
    /** The class loader for this component
     */
    protected static final ClassLoader loader = LogHelperEntityLifecycle.class.getClassLoader();
    
    /** The bundle name for this component
     */
    protected static final String bundleName = "com.sun.jdo.spi.persistence.support.ejb.cmp.Bundle"; //NOI18N
    
    /** Return the logger for the entity lifecycle component
     */
    public static Logger getLogger() {
        return LogHelper.getLogger (componentName, bundleName, loader);
    }

}

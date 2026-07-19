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
 * LogHelperMappingConversion.java
 *
 * Created on June 9, 2004
 */


package com.sun.jdo.api.persistence.mapping.ejb;

import com.sun.jdo.spi.persistence.utility.logging.Logger;
import com.sun.jdo.spi.persistence.utility.logging.LogHelper;

/**
 *
 * @author Jie Leng
 */
class LogHelperMappingConversion {

    /** The component name for this component */
    private static final String componentName = "mapping.conversion"; // NOI18N

    /** The class loader for this component */
    private static final ClassLoader loader =
            LogHelperMappingConversion.class.getClassLoader();

    /** The bundle name for this component */
    private static final String bundleName =
            "com.sun.jdo.api.persistence.mapping.ejb.Bundle"; // NOI18N

    /**
     * @return The logger for the mapping generator component.
     */
    static Logger getLogger() {
        return LogHelper.getLogger(componentName, bundleName, loader);
    }
}

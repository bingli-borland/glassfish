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


package com.sun.jdo.spi.persistence.utility;


import com.sun.jdo.spi.persistence.utility.logging.Logger;
import com.sun.jdo.spi.persistence.utility.logging.LogHelper;

/** LogHelper for utility package.
 * @author Dave Bristor
 */
public class LogHelperUtility  {
    /** The component name for this component
     */
    private static final String componentName = "utility"; // NOI18N

    /** The class loader for this component
     */
    private static final ClassLoader loader = 
        LogHelperUtility.class.getClassLoader();

    /** The bundle name for this component
     */
    private static final String bundleName = 
        "com.sun.jdo.spi.persistence.utility.Bundle"; // NOI18N

    /** Return the logger for this component
     */
    public static Logger getLogger() {
        return LogHelper.getLogger(componentName, bundleName, loader);
    }
}

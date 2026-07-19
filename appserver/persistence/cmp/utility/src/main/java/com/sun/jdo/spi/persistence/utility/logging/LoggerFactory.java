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


package com.sun.jdo.spi.persistence.utility.logging;

/** This interface provides for isolation between the JDO components that
 * need logging services and the implementation of the service.  
 * <P>
 * This interface has no JDK 1.4 dependencies.
 *
 * @author  Craig Russell
 * @version 1.0
 */

public interface LoggerFactory {
    
    /** Get a Logger.  The class that implements this interface is responsible
     * for creating a logger for the named component.
     * The bundle name and class loader are passed to allow the implementation
     * to properly find and construct the internationalization bundle.
     * @param loggerName the relative name of this logger
     * @param bundleName the fully qualified name of the resource bundle
     * @param loader the class loader used to load the resource bundle, or null
     * @return the logger
     */
    Logger getLogger (String loggerName, String bundleName, ClassLoader loader);
}


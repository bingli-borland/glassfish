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


package com.sun.jdo.spi.persistence.support.sqlstore.ejb;

import java.security.AccessController;
import java.security.PrivilegedAction;

import com.sun.jdo.spi.persistence.utility.logging.LoggerFactoryJDK14;
import com.sun.jdo.spi.persistence.utility.logging.LoggerJDK14;


/**
 *
 * @author  Craig Russell
 * @version 1.0
 */

public class LoggerFactoryiAS extends LoggerFactoryJDK14 {

    /** The top level of the logger domain for application server.
     */
    protected String DOMAIN_ROOT = "javax.enterprise.resource.jdo."; //NOI18N

    /** Creates new LoggerFactory */
    public LoggerFactoryiAS() {
    }

    
    protected String getDomainRoot() {
        return DOMAIN_ROOT;
    }
    
    /** Create a new Logger.  Create a logger for the named component.
     * The bundle name is passed to allow the implementation
     * to properly find and construct the internationalization bundle.
     *
     * This operation is executed as a privileged action to allow
     * permission access for the following operations:
     * ServerLogManager.initializeServerLogger
     *
     * @param absoluteLoggerName the absolute name of this logger
     * @param bundleName the fully qualified name of the resource bundle
     * @return the logger
     */  
    protected LoggerJDK14 createLogger (final String absoluteLoggerName, 
                                        final String bundleName) {
        return (LoggerJDK14) AccessController.doPrivileged ( 
            new PrivilegedAction () {
                public Object run () {
                    LoggerJDK14 result = new LoggerJDK14(absoluteLoggerName, bundleName);
                    //Handlers and Formatters will be set in addLogger().
                    //ServerLogManager.initializeServerLogger(result);
                    
                    return result;
                } 
            } 
        );
    }
    
    /**
     * This method is a no-op in the Sun ONE Application server.
     */
    protected void configureFileHandler(LoggerJDK14 logger) {
    }    

}


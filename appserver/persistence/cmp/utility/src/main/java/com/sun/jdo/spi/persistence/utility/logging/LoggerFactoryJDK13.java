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

/** This is a factory which constructs Loggers suitable for JDK1.3.
 *
 * @author  Craig Russell
 * @version 1.0
 */
public class LoggerFactoryJDK13 extends AbstractLoggerFactory
{
	/** Creates new LoggerFactoryJDK13 */
	public LoggerFactoryJDK13 ()
	{
	}

	/** Create a new Logger.  Subclasses are responsible for creating a 
	 * logger for the named component.  The bundle name and class loader 
	 * are passed to allow the implementation to properly find and 
	 * construct the internationalization bundle.
	 * @param absoluteLoggerName the absolute name of this logger
	 * @param bundleName the fully qualified name of the resource bundle
	 * @param loader the class loader used to load the resource bundle, or null
	 * @return the logger
	 */
	protected Logger createLogger (String absoluteLoggerName, 
		String bundleName, ClassLoader loader)
	{
		return new LoggerJDK13(absoluteLoggerName, bundleName, loader);
	}
}


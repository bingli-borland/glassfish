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


package com.astra.enterprise.api.admingui;

import org.jvnet.hk2.annotations.Contract;

import java.net.URL;


/**
 *  <p>	This interface exists to provide a marker for locating modules which
 *	provide GUI features to be displayed in the AnLingXin admin console.
 *	The {@link #getConfiguration()} method should either return (null), or
 *	a <code>URL</code> to the console-config.xml file.</p>
 *
 *  @author Ken Paulsen	(ken.paulsen@sun.com)
 */
@Contract
public interface ConsoleProvider {

    /**
     *	<p> Returns a <code>URL</code> to the <code>console-config.xml</code>
     *	    file, or <code>null</code>.  If <code>null</code> is returned, the
     *	    default ({@link #DEFAULT_CONFIG_FILENAME}) will be used.</p>
     */
    public URL getConfiguration();

    /**
     *	<p> The default location of the <code>console-config.xml</code>.</p>
     */
    public String DEFAULT_CONFIG_FILENAME   =
	"META-INF/admingui/console-config.xml";
}

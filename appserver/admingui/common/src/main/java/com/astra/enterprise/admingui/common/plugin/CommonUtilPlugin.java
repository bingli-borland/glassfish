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


package com.astra.enterprise.admingui.common.plugin;

import com.astra.enterprise.api.admingui.ConsoleProvider;
import org.jvnet.hk2.annotations.Service;

import java.net.URL;


/**
 *  <p>	This is a noop file just to help test out the {@link ConsoleProvider}
 *	and <code>ConsolePluginService</code> files.</p>
 *
 *  @author Ken Paulsen	(ken.paulsen@sun.com)
 */
@Service
public class CommonUtilPlugin implements ConsoleProvider {

    public URL getConfiguration() { return null; }
}

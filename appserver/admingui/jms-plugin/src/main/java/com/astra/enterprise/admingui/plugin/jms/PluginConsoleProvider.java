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


package com.astra.enterprise.admingui.plugin.jms;

import com.astra.enterprise.api.admingui.ConsoleProvider;
import org.jvnet.hk2.annotations.Service;

import java.net.URL;

/**
 *  <p> This class serves as a marker to indicate this OSGi bundle provides GUI
 *      content which is to be displayed in the AnLingXin admin console.  The
 *      {@link #getConfiguration()} method should either return
 *      <code>(null)</code>, or a <code>URL</code> to the
 *      <code>console-config.xml</code> file.</p>
 *
 *  @author Ken Paulsen (ken.paulsen@sun.com)
 */
@Service
public class PluginConsoleProvider implements ConsoleProvider {

    /**
     * <p> Returns a <code>URL</code> to the <code>console-config.xml</code>
     *     file, or <code>null</code>.  If <code>null</code> is returned, the
     *     default ("META-INF/admingui/console-config.xml") will be used.</p>
     */
    public URL getConfiguration() {
        return null;
    }
}

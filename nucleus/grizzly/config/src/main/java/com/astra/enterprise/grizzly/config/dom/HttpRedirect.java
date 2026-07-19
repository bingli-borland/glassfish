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


package com.astra.enterprise.grizzly.config.dom;

import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.types.PropertyBag;

/**
 * <p>
 * A {@link Protocol} which redirects an HTTP(S) request to a different location
 * using HTTP 302 redirection semantics.
 * </p>
 */
@Configured
public interface HttpRedirect extends ConfigBeanProxy, PropertyBag {
    int PORT = -1;
    boolean SECURE = false;

    /**
     * @return the network port the request should be redirected to.  If no
     *         value was specified, the default of <code>-1</code> will be returned
     *         which signifies a redirection to the same port the current request
     *         was made on
     */
    @Attribute(defaultValue = "" + PORT, dataType = Integer.class)
    @Range(min=-1, max=65535)
    String getPort();

    @SuppressWarnings({"UnusedDeclaration"})
    void setPort(String port);

    /**
     * @return <code>true</code> will redirect the request using <code>HTTPS</code>
     *         where as a value of <code>false</code> will use <code>HTTP</code>
     */
    @Attribute(defaultValue = "" + SECURE, dataType = Boolean.class)
    String getSecure();

    @SuppressWarnings({"UnusedDeclaration"})
    void setSecure(String value);
    
}

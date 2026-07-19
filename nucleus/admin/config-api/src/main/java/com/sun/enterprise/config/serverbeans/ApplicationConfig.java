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


package com.sun.enterprise.config.serverbeans;

import java.beans.PropertyVetoException;
import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Configured;

/**
 * Represents the {@literal <application-config>} child element of {@literal <application-ref>}.
 * <p>
 * The <code>type</code> attribute identifies the container type for which
 * the application configuration customizations apply.
 * <p>
 * Each different container type provides its own sub-interface of ApplicationConfig
 * to reprsent the customizable parts of its application config information.
 * See WebAppConfig in web/webgui-plugin-common for an example.
 * 
 * @author tjquinn
 */
@Configured
public interface ApplicationConfig extends ConfigBeanProxy {
}

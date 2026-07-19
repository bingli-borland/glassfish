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


package org.jvnet.hk2.config;

import java.lang.reflect.InvocationHandler;

/**
 * All views of @Configured interface implementation must implement this
 * interface
 *
 * @author Jerome Dochez
 */
public interface ConfigView extends InvocationHandler {

    public ConfigView getMasterView();

    public void setMasterView(ConfigView view);

    public <T extends ConfigBeanProxy> Class<T> getProxyType();

    public <T extends ConfigBeanProxy> T getProxy(Class<T> proxyType);
}

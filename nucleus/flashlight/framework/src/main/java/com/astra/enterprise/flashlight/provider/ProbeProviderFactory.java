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


package com.astra.enterprise.flashlight.provider;

import org.jvnet.hk2.annotations.Contract;

/**
 * @author Mahesh Kannan
 *         Date: May 22, 2008
 */
@Contract
public interface ProbeProviderFactory {
    void dtraceEnabledChanged(boolean newValue);

    void monitoringEnabledChanged(boolean newValue);

    public <T> T getProbeProvider(Class<T> providerClazz)
            throws InstantiationException, IllegalAccessException;

    public <T> T getProbeProvider(Class<T> providerClazz, String invokerId)
            throws InstantiationException, IllegalAccessException;

    public <T> T getProbeProvider(String moduleName, String providerName, String appName, Class<T> clazz)
            throws InstantiationException, IllegalAccessException;

    public void unregisterProbeProvider(Object probeProvider);

    public void processXMLProbeProviders(ClassLoader cl, String xml, boolean inBundle);

    public void addProbeProviderEventListener(ProbeProviderEventListener listener);

    public void removeProbeProviderEventListener(ProbeProviderEventListener listener);
}

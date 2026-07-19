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


package com.astra.enterprise.api.monitoring;

import com.astra.enterprise.api.monitoring.ProbeProviderInfo;
import org.jvnet.hk2.annotations.Contract;

/**
 *
 * @author bnevins
 */

@Contract
public interface DTraceContract {
    boolean isSupported();
    <T> T getProvider(Class<T> t);
    <T> T getProvider(ProbeProviderInfo ppi);
    Class getInterface(ProbeProviderInfo ppi);
}

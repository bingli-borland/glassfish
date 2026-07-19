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

/**
 * This information needs to be shared by more than one module.
 * The bare minimum info contained in a FlashlightProbe that a value-add module needs
 * @author bnevins
 */
public interface ProbeProviderInfo {
    String      getProbeProviderName();
    String      getModuleProviderName();
    String      getModuleName();
    Class       getProviderClass();
    ProbeInfo[] getProbesInfo();
    void        setDTraceInstrumented(boolean b);
    boolean     isDTraceInstrumented();
}

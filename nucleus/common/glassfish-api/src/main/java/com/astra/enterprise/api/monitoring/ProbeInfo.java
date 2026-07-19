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

import java.lang.reflect.Method;

/**
 * The bare minimum info contained in a FlashlightProbe that a value-add module needs
 * The names look weird because they match pre-existing methods.  Those methods were
 * already declared so they can not change...
 * @author bnevins
 */
public interface ProbeInfo {
    Class[]     getParamTypes();
    String      getProviderJavaMethodName();
    String      getProbeName();
    int         getId();
    String      getModuleName();
    String      getModuleProviderName();
    String      getProbeProviderName();
    String[]    getProbeParamNames();
    Method      getDTraceMethod();
}

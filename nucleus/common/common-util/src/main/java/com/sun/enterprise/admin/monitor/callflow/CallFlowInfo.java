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


/*
 * CallFlowInfo.java
 * $Id: CallFlowInfo.java,v 1.3 2005/12/25 04:10:35 tcfujii Exp $
 * $Date: 2005/12/25 04:10:35 $
 * $Revision: 1.3 $
 */

package com.sun.enterprise.admin.monitor.callflow;

public interface CallFlowInfo {
    public String getApplicationName();
    public String getModuleName();
    public String getComponentName();
    public ComponentType getComponentType();
    public java.lang.reflect.Method getMethod();
    public String getTransactionId();
    public String getCallerPrincipal();
    public Throwable getException();
}

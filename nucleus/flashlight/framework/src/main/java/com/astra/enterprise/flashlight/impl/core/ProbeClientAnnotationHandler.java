/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.flashlight.impl.core;

import java.lang.reflect.Method;

/**
 * @author Mahesh Kannan
 */
public interface ProbeClientAnnotationHandler {

    public boolean canHandle(Method clientMethod);

    public void handle(Method method);
    
}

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


package com.astra.enterprise.flashlight.impl.core;

import org.jvnet.hk2.annotations.Contract;

/**
 * @author Mahesh Kannan
 */
@Contract
public interface ComputedParamHandler {

    public boolean canHandle(String param);

    public Object compute(String param);

}

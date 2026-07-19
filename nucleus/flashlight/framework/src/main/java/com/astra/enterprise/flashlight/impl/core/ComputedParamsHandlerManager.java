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

import org.jvnet.hk2.annotations.Service;

import java.util.List;
import java.util.ArrayList;

/**
 * @author Mahesh Kannan
 */
@Service
public class ComputedParamsHandlerManager {

    private static ComputedParamsHandlerManager _me = new  ComputedParamsHandlerManager();

    List<ComputedParamHandler> handlers = new ArrayList<ComputedParamHandler>();

    private ComputedParamsHandlerManager() {}

    public static ComputedParamsHandlerManager getInstance() {
        return _me;
    }

    public synchronized void addComputedParamHandler(ComputedParamHandler handler) {
        handlers.add(handler);
    }

    public Object computeValue(String param) {
        Object value = null;
        for (ComputedParamHandler h : handlers) {
            if (h.canHandle(param)) {
                value = h.compute(param);
                break;
            }
        }
        return value;
    }
}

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

import java.util.Collection;
import java.util.ArrayList;

/**
 * @author Mahesh Kannan
 */

public class ProbeClientAnnotationHandlerManager {

    private static ProbeClientAnnotationHandlerManager _me = new ProbeClientAnnotationHandlerManager();

    private Collection<ProbeClientAnnotationHandler> handlers = new ArrayList<ProbeClientAnnotationHandler>();
    
    public static ProbeClientAnnotationHandlerManager getInstance() {
        return _me;
    }

    public void addClientAnnotationHandler(ProbeClientAnnotationHandler handler) {
        handlers.add(handler);
    }

}

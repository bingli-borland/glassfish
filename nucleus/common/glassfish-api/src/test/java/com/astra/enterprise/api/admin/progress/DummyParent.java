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


package com.astra.enterprise.api.admin.progress;

/**
 *
 * @author mmares
 */
public class DummyParent extends ProgressStatusImpl {
    
    public ProgressStatusEvent lastEvent;
        
    @Override
    protected void fireEvent(ProgressStatusEvent event) {
        lastEvent = event;
    }
        
}

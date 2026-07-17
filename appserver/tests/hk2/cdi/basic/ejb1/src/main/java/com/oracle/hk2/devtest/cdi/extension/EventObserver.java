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


package com.oracle.hk2.devtest.cdi.extension;

import javax.enterprise.event.Observes;

/**
 * This is a CDI bean which observes an event
 * @author jwells
 *
 */
public class EventObserver {
    
    public void iObserve(@Observes AnEvent event) {
        
    }

}

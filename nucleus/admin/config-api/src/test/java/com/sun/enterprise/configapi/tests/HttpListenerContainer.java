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


package com.sun.enterprise.configapi.tests;

import java.beans.PropertyChangeEvent;

import com.astra.enterprise.grizzly.config.dom.NetworkListener;
import org.glassfish.hk2.api.PerLookup;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import org.jvnet.hk2.annotations.Service;
import org.jvnet.hk2.config.ConfigListener;
import org.jvnet.hk2.config.UnprocessedChangeEvents;

import javax.inject.Inject;
import javax.inject.Named;

/**
 * Simple container code that is interested in getting notification of injected model changes
 *
 * @author Jerome Dochez
 */
@Service @PerLookup
public class HttpListenerContainer implements ConfigListener {

    @Inject
    @Named("http-listener-1")
    NetworkListener httpListener;

    volatile boolean received=false;
    
    public synchronized UnprocessedChangeEvents changed(PropertyChangeEvent[] events) {
        if (received) {
            // I am alredy happy
            return null;
        }
        assertTrue(events.length==1);
        String listenerName = ((NetworkListener) events[0].getSource()).getName();
        assertEquals("http-listener-1",listenerName);
        assertEquals("8989",events[0].getNewValue().toString());
        received = true;
        return null;
    }

}

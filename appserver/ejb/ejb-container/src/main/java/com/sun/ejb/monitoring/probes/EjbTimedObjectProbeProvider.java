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


package com.sun.ejb.monitoring.probes;

import org.glassfish.external.probe.provider.annotations.*;
import org.glassfish.gmbal.Description;

/**
 * Probe emitter for the Ejb Timed Object monitoring events. 
 * Used by the probe framework as an event notifier.
 *
 * @author Marina Vatkina
 */
@ProbeProvider(moduleProviderName="glassfish", moduleName="ejb", probeProviderName="timers")
public class EjbTimedObjectProbeProvider {

    @Probe(name="timerCreatedEvent")
    public void ejbTimerCreatedEvent() {}

    @Probe(name="timerRemovedEvent")
    public void ejbTimerRemovedEvent() {}

    @Probe(name="timerDeliveredEvent")
    public void ejbTimerDeliveredEvent() {}

}

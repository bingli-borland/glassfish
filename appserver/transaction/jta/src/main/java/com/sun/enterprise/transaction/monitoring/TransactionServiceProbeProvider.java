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


package com.sun.enterprise.transaction.monitoring;

import org.glassfish.external.probe.provider.annotations.*;
import org.glassfish.gmbal.Description;

/**
 * Probe emitter for the Transaction Service. Used by the probe framework as an event notifier.
 *
 * @author Marina Vatkina
 */
@ProbeProvider(moduleProviderName="glassfish", moduleName="transaction", probeProviderName="transaction-service")
public class TransactionServiceProbeProvider {

    @Probe(name="activated")
    public void transactionActivatedEvent() {}

    @Probe(name="deactivated")
    public void transactionDeactivatedEvent() {}

    @Probe(name="committed")
    public void transactionCommittedEvent() {}

    @Probe(name="rolledback")
    public void transactionRolledbackEvent() {}

    @Probe(name="freeze")
    public void freezeEvent(@ProbeParam("isFrozen") boolean b) {}
}

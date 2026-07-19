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


package org.jvnet.hk2.config;

import org.jvnet.hk2.annotations.Contract;

import java.beans.PropertyChangeEvent;
import java.util.List;

/**
 * Listener interface for objects interested in transaction events on the config beans.
 *
 * @author Jerome Dochez
 */
@Contract
public interface TransactionListener {

    /**
     *  Notification of a transaction with the list of property changes.
     *
     * @param changes
     */
    public void transactionCommited(List<PropertyChangeEvent> changes);

    /**
     * Nofication of unprocessed events by ConfigListener, usually requiring a server
     * restart.
     * 
     * @param changes
     */
    public void unprocessedTransactedEvents(List<UnprocessedChangeEvents> changes);
}

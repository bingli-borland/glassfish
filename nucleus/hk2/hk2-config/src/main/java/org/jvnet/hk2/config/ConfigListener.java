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

import java.beans.PropertyChangeEvent;

import org.jvnet.hk2.annotations.Contract;

/**
 * Any object injected with Configured object and willing to receive notifications
 * of changes should implement this interface. The injection manager will hook up
 * automatically the injected resources with this listener implementation.
 *
 * public class Example implements ConfigListener {
 *
 *  @Inject
 *  MyConfiguredObject o;
 *
 *
 *  public void changed(PropertyChangeEvent[] events) {
 *      // notification that o changed.
 *  }
 * }
 *
 * @author Jerome Dochez
 */
@Contract
public interface ConfigListener {

    /**
     * Notification that @Configured objects that were injected have changed
     *
     * @param events list of changes
     * @return the list of unprocessed events (requiring a restart) or null if all reconfiguration
     * was processed successfully
     */
    public UnprocessedChangeEvents changed(PropertyChangeEvent[] events) ;
}

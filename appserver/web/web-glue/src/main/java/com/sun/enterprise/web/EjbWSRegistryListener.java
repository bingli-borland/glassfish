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


package com.sun.enterprise.web;
import org.jvnet.hk2.annotations.Contract;

/**
 * This interface provides the contract for the Listener for EJB webservice endpoint registrations and unregistrations.
 *
 * Upon receiving an EJB webservice endpoint registration event, this
 * listener will register the EJB webservice endpoint's path as an ad-hoc
 * path with the web container, along with information about the
 * ad-hoc servlet responsible for servicing any requests on this path.
 *
 * Upon receiving an EJB webservice endpoint unregistration event, this
 * listener will unregister the EJB webservice endpoint's path as an
 * ad-hoc path from the web container.
 *
 * This will be called from the WebContainer
 *
 * @author Bhakti Mehta
 */
@Contract
public interface EjbWSRegistryListener {

    public void register();

    public void unregister();

    public void setContainer(WebContainer wc);
}

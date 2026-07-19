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


package com.astra.enterprise.internal.embedded;

import org.jvnet.hk2.annotations.Contract;

/**
 *
 * Port abstraction, used to bind several containers to the same port.
 *
 * @author Jerome Dochez
 */
@Contract
public interface Port {

    // default set of protocol we support
    public final static String HTTP_PROTOCOL = "http";
    public final static String HTTPS_PROTOCOL = "https";
    public final static String IIOP_PROTOCOL = "iiop";

    /**
     * Returns the port number occupied by this instance.
     *
     * @return port number
     */
    public int getPortNumber();

    /**
     * Unbinds (close) this port instance, releasing network resources at portNumber
     */
    public void close();

    // todo : return a list of protocols bound to this port.
}

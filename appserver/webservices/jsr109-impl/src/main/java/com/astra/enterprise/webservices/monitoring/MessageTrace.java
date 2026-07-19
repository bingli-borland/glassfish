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


package com.astra.enterprise.webservices.monitoring;


public interface MessageTrace {

    /**
     * Return the SOAPMessage as a string including the SOAPHeaders or not
     * @param includeHeaders the soap headers.
     * @return the soap message
     */
    public String getMessage(boolean includeHeaders);

    /**
     * Returns the endpoint this message originated from
     */
    public Endpoint getEndpoint();

    /**
     * Returns the transport dependent information
     */
    public TransportInfo getTransportInfo();

}

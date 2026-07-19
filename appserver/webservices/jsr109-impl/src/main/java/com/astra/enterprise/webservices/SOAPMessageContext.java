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


package com.astra.enterprise.webservices;

/**
 * This is a wrapper class over JAXWS's Packet interface - this is being added to minimize the changes
 * required for the AS's WS security and monitoring mechamisms to work properly.
 */
public interface SOAPMessageContext
    extends javax.xml.ws.handler.soap.SOAPMessageContext {

    /**
     * If there is a SOAPMessage already, use getSOAPMessage(). Ignore all other methods
     * @return
     */
    public boolean isAlreadySoap();
}

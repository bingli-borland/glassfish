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


package com.astra.enterprise.webservices.monitoring;

/**
 * Super interface for all transport dependent information
 *
 * @author Jerome Dochez
 */
public interface TransportInfo {

    /**
     * Return the transport type
     */
    public TransportType getTransportType();
}

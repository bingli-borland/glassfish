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
 * Superclass for all HTTP related transport information.
 *
 * @author dochez
 */
abstract public class HttpTransportInfo implements TransportInfo {
    
    /** Creates a new instance of HttpTransportInfo */
    public HttpTransportInfo() {
    }
    
    /**
     * @return the transport type
     */
    public TransportType getTransportType() {
        return TransportType.HTTP;
    }
}

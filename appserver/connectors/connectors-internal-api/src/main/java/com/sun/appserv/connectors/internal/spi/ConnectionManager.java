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


package com.sun.appserv.connectors.internal.spi;

import javax.resource.spi.ManagedConnectionFactory;
import javax.resource.spi.ConnectionRequestInfo;
import javax.resource.ResourceException;


public interface ConnectionManager extends javax.resource.spi.ConnectionManager {

    /**
     * API for internal glassfish modules (eg: jdbcra) to get a connection that does not take part
     * in transaction.<br>
     * @param mcf ManagedConnectionFactory
     * @param cxRequestInfo ConnectionRequestInfo
     * @return Connection
     * @throws ResourceException when unable to provide a connection
     */
    Object allocateNonTxConnection( ManagedConnectionFactory mcf,
        ConnectionRequestInfo cxRequestInfo ) throws ResourceException;

    /**
     * provides the JndiName of the resource
     * @return jndi name
     */
    String getJndiName() ;
}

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


package com.sun.appserv.connectors.spi;

/**
 * An optional interface that could be implemented by a resource adapter's
 * ManagedConnectionFactory to be notified of the configured "transaction-support"
 * of the connection pool associated with the ManagedConnectionFactory instance
 */
public interface ConfigurableTransactionSupport {
    public void setTransactionSupport(com.sun.appserv.connectors.spi.TransactionSupport ts);

}


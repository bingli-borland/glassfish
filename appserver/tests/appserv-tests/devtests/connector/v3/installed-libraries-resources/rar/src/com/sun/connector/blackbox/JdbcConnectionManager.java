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


package com.sun.connector.blackbox;

import javax.resource.ResourceException;
import javax.resource.spi.ConnectionManager;
import javax.resource.spi.ConnectionRequestInfo;
import javax.resource.spi.ManagedConnection;
import javax.resource.spi.ManagedConnectionFactory;
import java.io.Serializable;

/**
 * The default ConnectionManager implementation for the
 * non-managed scenario
 *
 * @author Tony Ng
 */
public class JdbcConnectionManager implements ConnectionManager, Serializable {

    public JdbcConnectionManager() {
    }

    public Object allocateConnection(ManagedConnectionFactory mcf,
                                     ConnectionRequestInfo info)
            throws ResourceException {

        ManagedConnection mc =
                mcf.createManagedConnection(null, info);

        return mc.getConnection(null, info);
    }
}

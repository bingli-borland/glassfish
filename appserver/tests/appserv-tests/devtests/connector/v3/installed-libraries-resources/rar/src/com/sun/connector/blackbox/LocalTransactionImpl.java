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
import javax.resource.spi.EISSystemException;
import javax.resource.spi.LocalTransaction;
import java.sql.Connection;
import java.sql.SQLException;

/**
 * @author Tony Ng
 */
public class LocalTransactionImpl implements LocalTransaction {

    // XXX TODO: call sequence, tx.begin

    private JdbcManagedConnection mc;

    public LocalTransactionImpl(JdbcManagedConnection mc) {
        this.mc = mc;
    }

    public void begin() throws ResourceException {
        try {
            Connection con = mc.getJdbcConnection();
            con.setAutoCommit(false);
        } catch (SQLException ex) {
            ResourceException re = new EISSystemException(ex.getMessage());
            re.setLinkedException(ex);
            throw re;
        }
    }

    public void commit() throws ResourceException {
        Connection con = null;
        try {
            con = mc.getJdbcConnection();
            con.commit();
        } catch (SQLException ex) {
            ResourceException re = new EISSystemException(ex.getMessage());
            re.setLinkedException(ex);
            throw re;
        } finally {
            try {
                con.setAutoCommit(true);
            } catch (Exception ex) {
            }
        }
    }

    public void rollback() throws ResourceException {
        Connection con = null;
        try {
            con = mc.getJdbcConnection();
            con.rollback();
        } catch (SQLException ex) {
            ResourceException re = new EISSystemException(ex.getMessage());
            re.setLinkedException(ex);
            throw re;
        } finally {
            try {
                con.setAutoCommit(true);
            } catch (Exception ex) {
            }
        }
    }
}

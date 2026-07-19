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


package com.sun.gjc.util;

import java.sql.SQLException;

/**
 * Object closed listener that will be used to intimate listeners to perform
 * operations after an object is closed.
 *
 * @author Shalini M
 */
public interface ResultSetClosedEventListener {

    /**
     * Used to perform operations like statement closeOnCompletion when the
     * result set object is closed.
     */
    public void resultSetClosed() throws SQLException;
}

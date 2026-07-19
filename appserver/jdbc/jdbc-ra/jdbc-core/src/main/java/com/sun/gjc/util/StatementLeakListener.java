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
 * Leak listener that will be used by StatementLeakDetector to intimate the
 * listeners during statement leaks and to print statement leak stack traces and
 * reclaim leaked statements if statement-leak-reclaim is turned ON.
 *
 * @author Shalini M
 */
public interface StatementLeakListener {

    /**
     * Reclaim the leaked statement
     */
    public void reclaimStatement() throws SQLException;

}

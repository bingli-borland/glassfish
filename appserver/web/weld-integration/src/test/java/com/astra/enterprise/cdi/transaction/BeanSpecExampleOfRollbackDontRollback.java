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


package com.astra.enterprise.cdi.transaction;

import javax.transaction.Transactional;
import java.sql.SQLException;
import java.sql.SQLWarning;

@Transactional(rollbackOn={SQLException.class}, dontRollbackOn={SQLWarning.class})
public class BeanSpecExampleOfRollbackDontRollback {
    public String throwSQLException() throws SQLException {
      throw new SQLException("test SQLException");
    }
    public String throwSQLWarning() throws SQLWarning {
        throw new SQLWarning("test SQLWarning");
    }
}

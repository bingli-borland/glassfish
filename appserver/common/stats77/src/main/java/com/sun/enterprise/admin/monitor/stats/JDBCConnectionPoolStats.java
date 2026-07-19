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


package com.sun.enterprise.admin.monitor.stats;
 
import com.astra.enterprise.j2ee.statistics.CountStatistic;


/**
 * A Stats interface to represent the statistical data exposed by a JDBC 
 * Connection Pool.
 * It inherits from the ConnectionPoolStats interface and as of now($Revision: 1.3 $) 
 * does not provide any additional methods.
 * @author Murali Vempaty
 * @since S1AS8.0
 * @version $Revision: 1.3 $
 */
public interface JDBCConnectionPoolStats extends ConnectionPoolStats {
    
}

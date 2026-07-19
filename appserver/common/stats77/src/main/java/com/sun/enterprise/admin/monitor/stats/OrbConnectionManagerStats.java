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
import com.astra.enterprise.j2ee.statistics.Stats;
import com.astra.enterprise.j2ee.statistics.CountStatistic;
import com.astra.enterprise.j2ee.statistics.BoundedRangeStatistic;

/**
 * Stats interface for the monitorable attributes of the
 * ORBConnectionManager
 * This combines the statistics that were exposed in 7.0
 * with the new ones.
 */
public interface OrbConnectionManagerStats extends Stats {
    
    /** Returns the total number of connections to the ORB as an instance of BoundedRangeStatistic.
	 * @return		an instance of {@link BoundedRangeStatistic}     
	 */
    public BoundedRangeStatistic getTotalConnections();
    
    /** Returns the total number of idle connections to the ORB as an instance of CountStatistic.
	 * @return		an instance of {@link CountStatistic}     
	 */
    public CountStatistic getConnectionsIdle();
    
    /** Returns the total number of in-use connections to the ORB as an instance of CountStatistic.
	 * @return		an instance of {@link CountStatistic}     
	 */
    public CountStatistic getConnectionsInUse();   
}

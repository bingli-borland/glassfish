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


package com.sun.enterprise.admin.monitor.stats.lb;

// 
// This interface has all of the bean info accessor methods.
// 

public interface LoadBalancerStatsInterface {
	public void setClusterStats(com.sun.enterprise.admin.monitor.stats.lb.ClusterStats[] value);

	public void setClusterStats(int index, com.sun.enterprise.admin.monitor.stats.lb.ClusterStats value);

	public int addClusterStats(com.sun.enterprise.admin.monitor.stats.lb.ClusterStats value);

	public com.sun.enterprise.admin.monitor.stats.lb.ClusterStats[] getClusterStats();

	public int removeClusterStats(com.sun.enterprise.admin.monitor.stats.lb.ClusterStats value);

	public java.util.List fetchClusterStatsList();

	public int sizeClusterStats();

	public com.sun.enterprise.admin.monitor.stats.lb.ClusterStats getClusterStats(int index);

}

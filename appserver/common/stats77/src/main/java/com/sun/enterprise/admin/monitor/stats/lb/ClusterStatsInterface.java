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

public interface ClusterStatsInterface {
	public java.lang.String getId();

	public void setInstanceStats(com.sun.enterprise.admin.monitor.stats.lb.InstanceStats[] value);

	public com.sun.enterprise.admin.monitor.stats.lb.InstanceStats[] getInstanceStats();

	public void setInstanceStats(int index, com.sun.enterprise.admin.monitor.stats.lb.InstanceStats value);

	public com.sun.enterprise.admin.monitor.stats.lb.InstanceStats getInstanceStats(int index);

	public int sizeInstanceStats();

	public java.util.List fetchInstanceStatsList();

	public int addInstanceStats(com.sun.enterprise.admin.monitor.stats.lb.InstanceStats value);

	public int removeInstanceStats(com.sun.enterprise.admin.monitor.stats.lb.InstanceStats value);

	public void setId(java.lang.String value);

}

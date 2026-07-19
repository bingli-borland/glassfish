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


package com.astra.enterprise.admin.amx.j2ee;

import javax.management.j2ee.statistics.Stats;
import com.astra.enterprise.admin.amx.annotation.ManagedAttribute;

/**
	Defines access to Stats.
 */
public interface StatisticsProvider
{
	/**
		Return a Stats object
		
		@return the Stats object or null if not available
	 */
 	@ManagedAttribute
	public Stats		getStats();
}

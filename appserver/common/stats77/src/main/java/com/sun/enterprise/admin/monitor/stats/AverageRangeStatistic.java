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

import com.astra.enterprise.j2ee.statistics.RangeStatistic;

/** An interface that Specifies standard measurements of the lowest and highest values an attribute has held 
 * as well as its current value.  Extending RangeStatistic, it also provides the average value.
 * @author Larry White
 * @author Kedar Mhaswade
 * @since S1AS8.1
 * @version 1.0
 */

/**
 *
 * @author  lwhite
 */
public interface AverageRangeStatistic extends RangeStatistic {
    
    public long getAverage();
    
}

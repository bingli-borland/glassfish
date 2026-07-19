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


package com.astra.enterprise.flashlight.statistics;

import com.astra.enterprise.flashlight.datatree.TreeNode;
import org.jvnet.hk2.annotations.Contract;
import org.glassfish.external.statistics.RangeStatistic;
/**
 * @author Harpreet SIngh
 */

@Contract
public interface Average extends RangeStatistic{

    public void addDataPoint(long value);

    public double getAverage();

    public long getSize();

    public void setReset ();
    
    public long getMin ();
    
    public long getMax ();

    public long getTotal ();
}

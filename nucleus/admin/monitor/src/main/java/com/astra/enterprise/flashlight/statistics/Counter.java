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


/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.astra.enterprise.flashlight.statistics;

import org.glassfish.external.statistics.CountStatistic;
import com.astra.enterprise.flashlight.datatree.TreeNode;
import com.astra.enterprise.flashlight.datatree.TreeElement;
import org.jvnet.hk2.annotations.Contract;

/**
 * TBD Implement Java EE Statistics
 * @author Harpreet Singh
 */
@Contract 
public interface Counter extends TreeNode, CountStatistic{

    public void decrement();

    public long getCount();

    public void increment();

    public void setCount(long count);

    public void setReset(boolean reset);
    
    public void increment(long delta);
}

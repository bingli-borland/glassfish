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

import org.glassfish.external.statistics.TimeStatistic;
import com.astra.enterprise.flashlight.datatree.TreeNode;
import org.jvnet.hk2.annotations.Contract;

/**
 * @author Harpreet Singh
 */

public interface TimeStats extends TreeNode , TimeStatistic {
    
    public double getTime ();
    public void setTime (long time);
    public void entry ();
    public void exit ();
    public long getMinimumTime ();
    public long getMaximumTime ();
    
    public long getTimesCalled ();
    public void setReset (boolean reset);
    
}

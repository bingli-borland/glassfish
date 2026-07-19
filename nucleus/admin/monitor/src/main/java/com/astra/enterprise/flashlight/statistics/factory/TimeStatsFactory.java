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

package com.astra.enterprise.flashlight.statistics.factory;

import com.astra.enterprise.flashlight.statistics.TimeStats;
import com.astra.enterprise.flashlight.statistics.impl.TimeStatsMillisImpl;
import com.astra.enterprise.flashlight.statistics.impl.TimeStatsNanosImpl;

/**
 *
 * @author Harpreet Singh
 */
public class TimeStatsFactory {

    public static TimeStats createTimeStatsMilli (){
        return new TimeStatsMillisImpl ();
    }
    
    public static TimeStats createTimeStatsNano (){
        return new TimeStatsNanosImpl ();
    }
}

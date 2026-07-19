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

package com.astra.enterprise.flashlight.statistics.impl;

import com.astra.enterprise.flashlight.statistics.TimeStatsMillis;

import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PerLookup;

/**
 *
 * @author Harpreet Singh
 */
@Service (name="timeStatsMillis")
@PerLookup
public class TimeStatsMillisImpl extends TimeStatsAbstractImpl
    implements TimeStatsMillis {
    
    private String NAME = "timeStatsMillis";
    private String UNIT = "Milli seconds";
    private String DESCRIPTION = "TimeStatistic Milli Seconds";
    
    public TimeStatsMillisImpl (){
        super.setName(NAME);
        super.setEnabled(true);
    }
    @Override
    public void entry (){
        super.postEntry (System.currentTimeMillis());
    }
    
    @Override
    public void exit() {
        super.postExit (System.currentTimeMillis());
      }
    @Override 
    public Object getValue (){
        return getTime ();
    }

    public String getUnit() {
        return this.UNIT;
    }

    public String getDescription() {
        return this.DESCRIPTION;
    }
    public String toString() {
        return "Statistic " + getClass().getName() + NEWLINE +
                "Name: " + getName() + NEWLINE +
                "Description: " + getDescription() + NEWLINE +
                "Unit: " + getUnit() + NEWLINE +
                "LastSampleTime: " + getLastSampleTime() + NEWLINE +
                "StartTime: " + getStartTime();
    }
}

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

import com.astra.enterprise.flashlight.statistics.TimeStatsNanos;

import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PerLookup;

/**
 *
 * @author Harpreet Singh
 */
@Service(name = "timeStatsNanos")
@PerLookup
public class TimeStatsNanosImpl extends TimeStatsAbstractImpl
        implements TimeStatsNanos {

    private String NAME = "timeStatsNanos";
    private String DESCRIPTION = "TimeStatistic Nano";
    private String UNIT = "Nano seconds";

    public TimeStatsNanosImpl() {
        super.setName(NAME);
        super.setEnabled(true);
    }

    @Override
    public void entry() {
        super.postEntry(System.nanoTime ());
    }

    @Override
    public void exit() {
        super.postExit(System.nanoTime());
    }

    @Override
    public Object getValue() {
        return getTime();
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

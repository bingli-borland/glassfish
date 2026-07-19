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


package com.astra.enterprise.iiop.util;
import org.glassfish.external.statistics.Statistic;

/**
 * This is the common base class for the collection of statistics
 * for the threadpool and orb connection manager.
 *
 * @author Pramod Gopinath
 */

public class ORBCommonStatsImpl {

    private GenericStatsImpl genericStatsDelegate;

    protected ORBCommonStatsImpl() {
    }

    protected void initialize(String statInterfaceName) {
        try{
           genericStatsDelegate =  new GenericStatsImpl(statInterfaceName, this);
        } catch(ClassNotFoundException cnfEx) {
            throw new RuntimeException(statInterfaceName + " not found", cnfEx);
        }
    }

    public Statistic getStatistic(String statName) {
        return genericStatsDelegate.getStatistic(statName);
    }

    public String[] getStatisticNames() {
        return genericStatsDelegate.getStatisticNames();
    }

    public Statistic[] getStatistics() {
        return genericStatsDelegate.getStatistics();
    }

    

}

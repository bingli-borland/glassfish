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


package com.astra.enterprise.j2ee.statistics;

/**
 * Specifies standard measurements of the upper and lower limits of the value of an attribute. 
 */
public interface BoundaryStatistic extends Statistic {
    /**
     * The upper limit of the value of this attribute. 
     */
    long getUpperBound();

    /**
     * The lower limit of the value of this attribute.The upper limit of the value of this attribute. 
     */
    long getLowerBound();
}

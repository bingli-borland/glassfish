/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.loadbalancer.admin.cli.reader.api;

import com.astra.enterprise.loadbalancer.admin.cli.transform.Visitor;

/**
 * Provides basic reading capabilites.
 *
 * @author Satish Viswanatham
 */
public interface BaseReader {

    /**
     * Accepts a visitor and calls its visit
     * method
     */
    public void accept(Visitor v) throws Exception;
}

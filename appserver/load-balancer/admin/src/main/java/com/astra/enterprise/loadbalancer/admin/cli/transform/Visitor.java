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


package com.astra.enterprise.loadbalancer.admin.cli.transform;

import com.astra.enterprise.loadbalancer.admin.cli.reader.api.BaseReader;

/**
 * Provides basic reading capabilites.
 *
 * @author Satish Viswanatham
 */
public interface Visitor {

    /**
     * Visit reader class 
     */
    void visit(BaseReader br) throws Exception;
}

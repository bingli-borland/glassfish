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
import com.astra.enterprise.loadbalancer.admin.cli.reader.api.HealthCheckerReader;
import com.astra.enterprise.loadbalancer.admin.cli.beans.Cluster;

/**
 * Provides transform capabilites for health checker
 *
 * @author Satish Viswanatham
 */
public class HealthCheckerVisitor implements Visitor {

    // ------ CTOR ------
    public HealthCheckerVisitor(Cluster c) {
        _c = c;
    }

    /**
     * Visit reader class 
     */
    @Override
    public void visit(BaseReader br) throws Exception{
        // FIXME, make as assert here about no class cast exception
		if (br instanceof HealthCheckerReader) {
			HealthCheckerReader hRdr = (HealthCheckerReader) br;
			_c.setHealthChecker(true);
			_c.setHealthCheckerUrl(hRdr.getUrl());
			_c.setHealthCheckerIntervalInSeconds(hRdr.getIntervalInSeconds());
			_c.setHealthCheckerTimeoutInSeconds(hRdr.getTimeoutInSeconds());
		}
    }
    //--- PRIVATE VARS ----
    Cluster _c = null;
}

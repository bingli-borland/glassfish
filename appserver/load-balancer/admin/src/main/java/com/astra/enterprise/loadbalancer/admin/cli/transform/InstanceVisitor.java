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
import com.astra.enterprise.loadbalancer.admin.cli.reader.api.InstanceReader;

import com.astra.enterprise.loadbalancer.admin.cli.beans.Cluster;

/**
 * Provides transform capabilites for instance
 *
 * @author Satish Viswanatham
 */
public class InstanceVisitor implements Visitor {

    // ------ CTOR ------
    public InstanceVisitor(Cluster c, int i) {
        _c = c;
        _i = i;
    }

    /**
     * Visit reader class 
     */
    @Override
    public void visit(BaseReader br) throws Exception{
        // FIXME, make as assert here about no class cast exception
		if (br instanceof InstanceReader) {
			InstanceReader iRdr = (InstanceReader) br;
			_c.setInstanceName(_i, iRdr.getName());
			_c.setInstanceEnabled(_i, "" + iRdr.getLbEnabled());
			_c.setInstanceDisableTimeoutInMinutes(_i,
					iRdr.getDisableTimeoutInMinutes());
			_c.setInstanceListeners(_i, iRdr.getListeners());
			_c.setInstanceWeight(_i, iRdr.getWeight());
		}
    }
    
    //--- PRIVATE VARS ----
    Cluster _c = null;
    int _i = 0;
}

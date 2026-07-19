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
import com.astra.enterprise.loadbalancer.admin.cli.reader.api.PropertyReader;

import com.astra.enterprise.loadbalancer.admin.cli.beans.Property;

/**
 * Provides transform capabilites for properties
 *
 * @author Satish Viswanatham
 */
public class PropertyVisitor implements Visitor {

    // ------ CTOR ------
    public PropertyVisitor(Property prop) {
        _prop = prop;
    }

    /**
     * Visit reader class 
     */
    @Override
    public void visit(BaseReader br) throws Exception {
        // FIXME, make as assert here about no class cast exception
		if (br instanceof PropertyReader) {
			PropertyReader pRdr = (PropertyReader) br;
			_prop.setName(pRdr.getName());
			_prop.setValue(pRdr.getValue());
			_prop.setDescription(pRdr.getDescription());
		}
    }
    //--- PRIVATE VARS ----
    Property _prop = null;
}

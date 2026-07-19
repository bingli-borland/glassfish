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
import com.astra.enterprise.loadbalancer.admin.cli.reader.api.IdempotentUrlPatternReader;

import com.astra.enterprise.loadbalancer.admin.cli.beans.WebModule;

/**
 * Provides transform capabilites for IdempotentUrlPattern
 *
 * @author Satish Viswanatham
 */
public class IdempotentUrlPatternVisitor implements Visitor {

    // ------ CTOR ------
    public IdempotentUrlPatternVisitor(WebModule m, int i) {
        _m = m;
        _i = i;
    }

    /**
     * Visit reader class 
     */
    @Override
    public void visit(BaseReader br) throws Exception {
        // FIXME, make as assert here about no class cast exception
		if (br instanceof IdempotentUrlPatternReader) {
			IdempotentUrlPatternReader iRdr = (IdempotentUrlPatternReader) br;
			_m.addIdempotentUrlPattern(true);
			_m.setAttributeValue(WebModule.IDEMPOTENT_URL_PATTERN, _i,
					URL_PATTERN, iRdr.getUrlPattern());
			_m.setAttributeValue(WebModule.IDEMPOTENT_URL_PATTERN, _i, RETRIES,
					iRdr.getNoOfRetries());
		}
    }
    //--- PRIVATE VARS ----
    WebModule _m = null;
    int _i = 0;
    private static final String URL_PATTERN = "UrlPattern";	//NOI18N
    private static final String RETRIES = "NoOfRetries";     //NOI18N
}

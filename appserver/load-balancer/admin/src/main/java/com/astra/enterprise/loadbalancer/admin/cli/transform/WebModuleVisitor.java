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
import com.astra.enterprise.loadbalancer.admin.cli.reader.api.LbReaderException;
import com.astra.enterprise.loadbalancer.admin.cli.reader.api.WebModuleReader;
import com.astra.enterprise.loadbalancer.admin.cli.reader.api.IdempotentUrlPatternReader;

import com.astra.enterprise.loadbalancer.admin.cli.beans.Cluster;
import com.astra.enterprise.loadbalancer.admin.cli.beans.WebModule;
import org.netbeans.modules.schema2beans.AttrProp;

/**
 * Provides transform capabilites for web module
 *
 * @author Satish Viswanatham
 */
public class WebModuleVisitor implements Visitor {

    // ------ CTOR ------
    public WebModuleVisitor(WebModule w, Cluster c) {
        _w = w;
        _c = c;
    }

    /**
     * Visit reader class 
     */
    @Override
    public void visit(BaseReader br) throws Exception {
        // FIXME, make as assert here about no class cast exception
		if (br instanceof BaseReader) {
			WebModuleReader wRdr = (WebModuleReader) br;

			_w.setContextRoot(wRdr.getContextRoot());

			String url = wRdr.getErrorUrl();
			if ((url != null) && (!"".equals(url))) {
				// XXX start of bug fix for 6171814
				_c.createAttribute(Cluster.WEB_MODULE, "error-url", "ErrorUrl",
						AttrProp.CDATA, null, "");
				// XXX end of bug fix for 6171814
				_w.setErrorUrl(wRdr.getErrorUrl());
			}

			_w.setEnabled(Boolean.toString(wRdr.getLbEnabled()));

			_w.setDisableTimeoutInMinutes(wRdr.getDisableTimeoutInMinutes());

			IdempotentUrlPatternReader[] iRdrs = wRdr.getIdempotentUrlPattern();

			if ((iRdrs != null) && (iRdrs.length > 0)) {
				for (int i = 0; i < iRdrs.length; i++) {
					iRdrs[i].accept(new IdempotentUrlPatternVisitor(_w, i));
				}
			}
		}
    }
    //--- PRIVATE VARS ----
    WebModule _w = null;
    Cluster _c = null;
}

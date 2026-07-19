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


package com.astra.enterprise.admin.rest.provider;

import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.ext.Provider;
import com.astra.enterprise.admin.rest.results.ActionReportResult;
import com.astra.enterprise.admin.rest.utils.xml.RestActionReporter;

/**
 * @author Ludovic Champenois
 * @author Jason Lee
 */
@Provider
@Produces({MediaType.APPLICATION_JSON, "application/x-javascript"})
public class ActionReportResultJsonProvider extends BaseProvider<ActionReportResult> {
    
    public ActionReportResultJsonProvider() {
        super(ActionReportResult.class, MediaType.APPLICATION_JSON_TYPE);
    }

    @Override
    public String getContent(ActionReportResult proxy) {
        RestActionReporter ar = (RestActionReporter)proxy.getActionReport();
        ActionReportJsonProvider provider = new ActionReportJsonProvider();
        return provider.getContent(ar);
    }

}

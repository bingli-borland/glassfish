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


package com.astra.enterprise.admin.rest.adapter;

import com.astra.enterprise.admin.restconnector.Constants;
import org.glassfish.hk2.api.ServiceLocator;

import java.util.HashSet;
import java.util.Set;

/**
 * ReST adapter for monitoring requests via HttpServlet interface
 *
 *
 */
public class RestMonitoringResourceProvider extends AbstractRestResourceProvider {
    public RestMonitoringResourceProvider() {
        super();
    }

    public Set<Class<?>> getResourceClasses(ServiceLocator habitat) {
//        return getLazyJersey().getResourcesConfigForMonitoring(habitat);
//    @Override
//    public Set<Class<?>> getResourcesConfigForMonitoring(ServiceLocator habitat) {
        final Set<Class<?>> r = new HashSet<Class<?>>();
        r.add(com.astra.enterprise.admin.rest.resources.MonitoringResource.class);

        r.add(com.astra.enterprise.admin.rest.provider.ActionReportResultHtmlProvider.class);
        r.add(com.astra.enterprise.admin.rest.provider.ActionReportResultJsonProvider.class);
        r.add(com.astra.enterprise.admin.rest.provider.ActionReportResultXmlProvider.class);

        return r;
    }

    @Override
    public String getContextRoot() {
        return Constants.REST_MONITORING_CONTEXT_ROOT;
    }
}

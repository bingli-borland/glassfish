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


package com.astra.enterprise.admin.rest.adapter;

import com.astra.enterprise.admin.restconnector.Constants;
import org.jvnet.hk2.annotations.Service;

/**
 * Adapter for REST monitoring interface
 *
 * @author Rajeshwar Patil, Ludovic Champenois
 * @author sanjeeb.sahoo@oracle.com
 */
@Service(name=Constants.REST_MONITORING_ADAPTER)
public class RestMonitoringAdapter extends RestAdapter {

    public RestMonitoringAdapter() {
        setRestResourceProvider(new RestMonitoringResourceProvider());
    }

}

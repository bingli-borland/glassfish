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

import org.jvnet.hk2.annotations.Service;

import com.astra.enterprise.admin.restconnector.Constants;

/**
 * Adapter for REST management interface
 * @author Rajeshwar Patil , Ludovic Champenois
 * @author sanjeeb.sahoo@oracle.com
 */
@Service(name=Constants.REST_MANAGEMENT_ADAPTER)
public class RestManagementAdapter extends RestAdapter {

    public RestManagementAdapter() {
        setRestResourceProvider(new RestManagementResourceProvider());
    }

}

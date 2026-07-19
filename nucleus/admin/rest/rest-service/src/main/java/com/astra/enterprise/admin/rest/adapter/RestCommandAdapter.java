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

import javax.inject.Inject;
import com.astra.enterprise.admin.restconnector.Constants;
import com.astra.enterprise.api.container.EndpointRegistrationException;
import org.jvnet.hk2.annotations.Service;

/**
 * Adapter for {@code asadmin} and {@code cadmin} communication.
 *
 * @author mmares
 * @author sanjeeb.sahoo@oracle.com
 */
@Service(name = Constants.REST_COMMAND_ADAPTER)
public class RestCommandAdapter extends RestAdapter {
    
    @Inject
    protected JerseyContainerCommandService jerseyContainerService;

    public RestCommandAdapter() {
        setRestResourceProvider(new RestCommandResourceProvider());
    }
    
    @Override
    protected JerseyContainer exposeContext() throws EndpointRegistrationException {
        return jerseyContainerService.getJerseyContainer();
    }

}

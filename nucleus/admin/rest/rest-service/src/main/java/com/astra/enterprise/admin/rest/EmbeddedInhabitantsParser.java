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


package com.astra.enterprise.admin.rest;

import com.astra.enterprise.admin.restconnector.ProxyRestCommandAdapter;
import com.astra.enterprise.admin.restconnector.ProxyRestManagementAdapter;
import com.astra.enterprise.admin.restconnector.ProxyRestMonitoringAdapter;
import org.glassfish.hk2.api.ServiceLocator;
import org.glassfish.hk2.bootstrap.PopulatorPostProcessor;
import org.glassfish.hk2.utilities.DescriptorImpl;


/**
 * Inhabitant decorator to removed unwanted services in embedded mode
 *
 * @author Jerome Dochez
 */
public class EmbeddedInhabitantsParser implements PopulatorPostProcessor {
    public String getName() {
        return "Embedded";
    }

//    public void decorate(InhabitantsParser inhabitantsParser) {
//        inhabitantsParser.drop(RestService.class);
//        inhabitantsParser.drop(ProxyRestManagementAdapter.class);
//        inhabitantsParser.drop(ProxyRestMonitoringAdapter.class);
//        inhabitantsParser.drop(ProxyRestAdminAdapter.class);
//    }

        @Override
        public DescriptorImpl process(ServiceLocator serviceLocator, DescriptorImpl descriptorImpl) {
                
                boolean skip = RestService.class.getCanonicalName().equals(descriptorImpl.getImplementation()) ||
                                ProxyRestManagementAdapter.class.getCanonicalName().equals(descriptorImpl.getImplementation()) ||
                                ProxyRestMonitoringAdapter.class.getCanonicalName().equals(descriptorImpl.getImplementation()) ||
                                ProxyRestCommandAdapter.class.getCanonicalName().equals(descriptorImpl.getImplementation());
                
                if (!skip) {
                        return descriptorImpl;
            }
                                
                return null;

        }
}



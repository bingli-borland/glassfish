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


package com.oracle.hk2.devtest.cdi.ejb1.ppp;

import org.glassfish.hk2.api.ServiceLocator;
import org.glassfish.hk2.bootstrap.PopulatorPostProcessor;
import org.glassfish.hk2.utilities.DescriptorImpl;

import com.oracle.hk2.devtest.cdi.ejb1.scoped.HK2Service;

/**
 * This post-processor will be placed into the META-INF/services
 * of the application.  The test will ensure that it has
 * been properly run
 * 
 * @author jwells
 *
 */
public class ApplicationPopulatorPostProcessor implements
        PopulatorPostProcessor {
    public static final String KEY = "key";
    public static final String VALUE = "value";

    /* (non-Javadoc)
     * @see org.glassfish.hk2.bootstrap.PopulatorPostProcessor#process(org.glassfish.hk2.api.ServiceLocator, org.glassfish.hk2.utilities.DescriptorImpl)
     */
    @Override
    public DescriptorImpl process(ServiceLocator serviceLocator,
            DescriptorImpl descriptorImpl) {
        if (!descriptorImpl.getAdvertisedContracts().contains(HK2Service.class.getName())) return descriptorImpl;
        
        descriptorImpl.addMetadata(KEY, VALUE);
        return descriptorImpl;
    }

}

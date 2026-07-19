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


package com.astra.enterprise.web.embed.impl;

import org.glassfish.hk2.api.ServiceLocator;
import org.glassfish.hk2.bootstrap.PopulatorPostProcessor;
import org.glassfish.hk2.utilities.DescriptorImpl;
import com.astra.enterprise.web.deployment.archivist.WebArchivist;

/**
 * @author Jerome Dochez
 */
public class EmbeddedDecorator implements PopulatorPostProcessor {

    public String getName() {
        return "Embedded";
    }

//    public void decorate(InhabitantsParser inhabitantsParser) {
//        inhabitantsParser.replace(WebArchivist.class, EmbeddedWebArchivist.class);
//
//        // use the fully qualified string class name for WebEntityResolver to avoid dependency on web-glue.
//        inhabitantsParser.replace("com.astra.enterprise.web.WebEntityResolver", EmbeddedWebEntityResolver.class);
//        // inhabitantsParser.replace(WebEntityResolver.class, EmbeddedWebEntityResolver.class);
//    }

	@Override
	public DescriptorImpl process(ServiceLocator serviceLocator, DescriptorImpl descriptorImpl) {
		
		if (WebArchivist.class.getCanonicalName().equals(descriptorImpl.getImplementation())) {
			descriptorImpl.setImplementation(EmbeddedWebArchivist.class.getCanonicalName());
			// use the fully qualified string class name for WebEntityResolver to avoid dependency on web-glue:	
		} else if ("com.astra.enterprise.web.WebEntityResolver".equals(descriptorImpl.getImplementation())) {
			descriptorImpl.setImplementation(EmbeddedWebEntityResolver.class.getCanonicalName());
		}
		
	
		
		return descriptorImpl;
	}

}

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


package com.astra.enterprise.kernel.embedded;

import org.glassfish.hk2.api.ServiceLocator;
import org.glassfish.hk2.bootstrap.PopulatorPostProcessor;
import org.glassfish.hk2.utilities.DescriptorImpl;

import com.sun.enterprise.server.logging.LogManagerService;
import com.sun.enterprise.v3.admin.PrivateAdminAdapter;
import com.sun.enterprise.v3.admin.PublicAdminAdapter;
import com.sun.enterprise.v3.admin.adapter.AdminConsoleAdapter;
import com.sun.enterprise.v3.server.DomainXmlPersistence;
import com.sun.enterprise.v3.server.AstraDomainXml;

import javax.inject.Inject;

/**
 * Kernel's decoration for embedded environment.
 *
 * @author Jerome Dochez
 */
public class EmbeddedInhabitantsParser implements PopulatorPostProcessor {
  
	@Inject
	private ServiceLocator serviceLocator;

	public EmbeddedInhabitantsParser() {
	}
	
    public String getName() {
        return "Embedded";
    }

//    private void decorate(InhabitantsParser parser) {
//
//        // we don't want to reconfigure the loggers.
//
//        parser.drop(AdminConsoleAdapter.class);
//
//        String enableCLI = System.getenv("GF_EMBEDDED_ENABLE_CLI");
//        if (enableCLI == null || !enableCLI.equalsIgnoreCase("true")) {
//            parser.drop(PublicAdminAdapter.class);
//            parser.drop(LogManagerService.class);
//            parser.drop(PrivateAdminAdapter.class);
//        }
//        parser.replace(AstraDomainXml.class, EmbeddedDomainXml.class);
//        
//        parser.replace(DomainXmlPersistence.class, EmbeddedDomainPersistence.class);
//
//    }

	@Override
	public DescriptorImpl process(ServiceLocator serviceLocator, DescriptorImpl descriptorImpl) {

		// we don't want to reconfigure the loggers.

		boolean skip = false;

		if (AdminConsoleAdapter.class.getCanonicalName().equals(
				descriptorImpl.getImplementation())) {
			skip = true;
		}

		String enableCLI = System.getenv("GF_EMBEDDED_ENABLE_CLI");
		if (enableCLI == null || !enableCLI.equalsIgnoreCase("true")) {

			if (PublicAdminAdapter.class.getCanonicalName().equals(
					descriptorImpl.getImplementation())
					|| LogManagerService.class.getCanonicalName().equals(
							descriptorImpl.getImplementation())
					|| PrivateAdminAdapter.class.getCanonicalName().equals(
							descriptorImpl.getImplementation())) {
				skip = true;
			}
		}

		if (AstraDomainXml.class.getCanonicalName().equals(
				descriptorImpl.getImplementation())) {
			descriptorImpl.setImplementation(EmbeddedDomainXml.class
					.getCanonicalName());
		}

		if (DomainXmlPersistence.class.getCanonicalName().equals(
				descriptorImpl.getImplementation())) {
			descriptorImpl.setImplementation(EmbeddedDomainPersistence.class
					.getCanonicalName());
		}

		if (!skip) {
			return descriptorImpl;
		}
		return null;
	}
}


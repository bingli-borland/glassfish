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


package com.sun.enterprise.glassfish.bootstrap;

import org.glassfish.hk2.api.PerLookup;
import org.glassfish.hk2.api.ServiceLocator;
import org.glassfish.hk2.bootstrap.PopulatorPostProcessor;
import org.glassfish.hk2.utilities.DescriptorImpl;
import javax.inject.Inject;

/**
 * Kernel's decoration for embedded environment.
 *
 * @author Jerome Dochez
 */
public class EmbeddedInhabitantsParser implements PopulatorPostProcessor {
  
	@Inject
	private ServiceLocator serviceLocator;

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

		if ("com.sun.enterprise.v3.admin.adapter.AdminConsoleAdapter".equals(
				descriptorImpl.getImplementation())) {
			skip = true;
		}

		String enableCLI = System.getenv("GF_EMBEDDED_ENABLE_CLI");
		if (enableCLI == null || !enableCLI.equalsIgnoreCase("true")) {

			if ("com.sun.enterprise.v3.admin.PublicAdminAdapter".equals(
					descriptorImpl.getImplementation())
					|| "com.sun.enterprise.server.logging.LogManagerService".equals(
							descriptorImpl.getImplementation())
					|| "com.sun.enterprise.v3.admin.PrivateAdminAdapter".equals(
							descriptorImpl.getImplementation())) {
				skip = true;
			}
		}

		if ("com.sun.enterprise.v3.server.AstraDomainXml".equals(
				descriptorImpl.getImplementation())) {
			descriptorImpl.setImplementation("com.astra.enterprise.kernel.embedded.EmbeddedDomainXml");
			descriptorImpl.setScope(PerLookup.class.getCanonicalName());
		} else if ("com.sun.enterprise.v3.server.DomainXmlPersistence".equals(
				descriptorImpl.getImplementation())) {
			descriptorImpl.setImplementation("com.astra.enterprise.kernel.embedded.EmbeddedDomainPersistence");
			descriptorImpl.setScope(PerLookup.class.getCanonicalName());
		} else if ("com.astra.enterprise.web.deployment.archivist.WebArchivist".equals(descriptorImpl.getImplementation())) {
            descriptorImpl.setImplementation("com.astra.enterprise.web.embed.impl.EmbeddedWebArchivist");
            descriptorImpl.setScope(PerLookup.class.getCanonicalName());
        } else if ("com.astra.enterprise.web.WebEntityResolver".equals(descriptorImpl.getImplementation())) {
            descriptorImpl.setImplementation("com.astra.enterprise.web.embed.impl.EmbeddedWebEntityResolver");
            descriptorImpl.setScope(PerLookup.class.getCanonicalName());
        }

		if (!skip) {
			return descriptorImpl;
		}
		return null;
	}
}


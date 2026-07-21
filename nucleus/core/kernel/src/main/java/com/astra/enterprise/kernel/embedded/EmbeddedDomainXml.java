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

import com.sun.enterprise.module.bootstrap.StartupContext;
import com.sun.enterprise.v3.server.AstraDomainXml;
import com.astra.enterprise.server.ServerEnvironmentImpl;
import javax.inject.Inject;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;

/**
 * Embedded domain.xml, can use externally pointed domain.xml
 *
 * @author Jerome Dochez
 * @author bhavanishankar@dev.java.net
 */
public class EmbeddedDomainXml extends AstraDomainXml {

    @Inject
    StartupContext startupContext;

    @Override
    protected URL getDomainXml(ServerEnvironmentImpl env) throws IOException {
        return getDomainXml(startupContext);
    }

    static URL getDomainXml(StartupContext startupContext) throws IOException {
        String configFileURI = startupContext.getArguments().getProperty(
                "com.astra.enterprise.embeddable.configFileURI");
        if (configFileURI != null) { // user specified domain.xml
            return URI.create(configFileURI).toURL();
        }
        String instanceRoot = startupContext.getArguments().getProperty(
                "com.sun.aas.instanceRoot");
        File domainXml = new File(instanceRoot, "config/domain.xml");
        if (domainXml.exists()) { // domain/config/domain.xml, if exists.
            return domainXml.toURI().toURL();
        }
        return EmbeddedDomainXml.class.getClassLoader().getResource(
                "com/astra/enterprise/embed/domain.xml");
    }

    @Override
    protected void upgrade() {
        // for now, we don't upgrade in embedded mode...
    }

}

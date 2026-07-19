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


package com.sun.enterprise.security;

import com.sun.enterprise.config.serverbeans.SecurityService;
import java.io.File;
import java.io.IOException;
import java.util.List;
import com.astra.enterprise.api.admin.ServerEnvironment;
import org.glassfish.hk2.api.ServiceLocator;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import org.jvnet.hk2.annotations.Contract;

/**
 * Utility contact to copy the security related config files
 * from the passed non-embedded instanceDir to the embedded
 * server instance's config.
 * This is implemented by the EmbeddedSecurityUtil class
 *
 * @author Nithya Subramanian
 */

@Contract
public interface EmbeddedSecurity {

    public void copyConfigFiles(ServiceLocator habitat, File fromInstanceDir, File domainXml) throws IOException, XMLStreamException;

    public String parseFileName(String fullFilePath);

    public boolean isEmbedded(ServerEnvironment se);

    public List<String> getKeyFileNames(SecurityService securityService);
}

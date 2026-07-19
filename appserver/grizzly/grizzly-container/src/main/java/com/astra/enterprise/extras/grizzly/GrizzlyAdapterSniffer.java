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


package com.astra.enterprise.extras.grizzly;

import javax.enterprise.deploy.shared.ModuleType;
import com.astra.enterprise.api.deployment.archive.ArchiveType;
import com.astra.enterprise.internal.deployment.GenericSniffer;
import org.jvnet.hk2.annotations.Service;

/**
 * Sniffs raw grizzly adapters in jar files
 *
 * @author Jerome Dochez
 */
@Service(name="grizzly")
public class GrizzlyAdapterSniffer extends GenericSniffer {
    
    final static private String[] containerNames = { "grizzly" };

    public GrizzlyAdapterSniffer() {
        super("grizzly", GrizzlyModuleDescriptor.DescriptorPath ,null);
    }

    @Override
    public String[] getContainersNames() {
        return containerNames;
    }

    /**
     *
     * This API is used to help determine if the sniffer should recognize
     * the current archive.
     * If the sniffer does not support the archive type associated with
     * the current deployment, the sniffer should not recognize the archive.
     *
     * @param archiveType the archive type to check
     * @return whether the sniffer supports the archive type
     *
     */
    @Override
    public boolean supportsArchiveType(ArchiveType archiveType) {
        if (archiveType.toString().equals(ModuleType.WAR.toString()) ||
            archiveType.toString().equals(ModuleType.EJB.toString())) {
            return true;
        }
        return false;
    }
}

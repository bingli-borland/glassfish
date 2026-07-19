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


package com.astra.enterprise.api.deployment.archive;

import com.astra.enterprise.api.deployment.DeployCommandParameters;
import org.jvnet.hk2.annotations.Contract;

import java.net.URI;

/**
 * @author Vivek Pandey
 *
 * ReadableArchiveFactory implementation should be packaged as a HK2 service, This factory implementation, when present
 * should be asked for a ReadableArchive during the deployment phase. For example, the DeployCommand can ask for
 * ReadableArchive from this factory from each of the v3 modules.
 *
 */
@Contract
public interface ReadableArchiveFactory {
    /**
     * Gives a ReadableArchive.
     *
     * @param archivePath Path to the application
     * @return returns null if it can not create archive
     */
    ReadableArchive open(URI archivePath, DeployCommandParameters commandProperties);
}

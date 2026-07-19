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


package com.astra.enterprise.api.admin;

import org.jvnet.hk2.annotations.Contract;

import java.io.File;
import java.util.Set;

/**
 * This is a contract which is used to locate all the jobs.xml files
 * on server startup
 * @author Bhakti Mehta
 */
@Contract
public interface JobLocator {

    /**
     * This method checks if there any any persisted and completed jobs
     * @return A list of the job files located in the system
     */
    public Set<File> locateJobXmlFiles();
}

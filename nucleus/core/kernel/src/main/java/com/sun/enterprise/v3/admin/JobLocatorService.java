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


package com.sun.enterprise.v3.admin;

import com.astra.enterprise.api.admin.JobLocator;
import org.jvnet.hk2.annotations.Service;

import java.io.File;
import java.util.*;

/**
 * This service will look for completed jobs from the jobs.xml
 * files and load the information
 *
 * @author Bhakti Mehta
 */
@Service(name = "job-locator")
public class JobLocatorService implements JobLocator {

    protected Set<File> jobFiles = (Set<File>) Collections.synchronizedSet(new HashSet<File>());

    @Override
    public Set<File> locateJobXmlFiles() {
        return jobFiles;
    }


    public void addFile(File file) {
        jobFiles.add(file);
    }
}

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
import javax.inject.Singleton;
import org.glassfish.hk2.api.PostConstruct;
import org.glassfish.hk2.api.ServiceLocator;
import org.jvnet.hk2.annotations.Service;

import javax.inject.Inject;
import java.io.File;
import java.util.Collection;
import java.util.HashSet;

/**
 * This service will scan for all jobs.xml
 * @author Bhakti Mehta
 */
@Service (name="job-filescanner")
@Singleton
public class JobFileScanner implements PostConstruct {

    @Inject
    private ServiceLocator serviceLocator;

    HashSet<File> persistedJobFiles ;

    @Override
    public void postConstruct() {

        Collection<JobLocator> services = serviceLocator.getAllServices(JobLocator.class);
        persistedJobFiles = new HashSet<File>() ;
        for (JobLocator locator: services) {
            persistedJobFiles.addAll(locator.locateJobXmlFiles());
        }
    }

    public HashSet<File> getJobFiles() {
        return persistedJobFiles;
    }
}

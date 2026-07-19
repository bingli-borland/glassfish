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

import java.io.File;

/**
 * This class stores some data about long running jobs which have completed
 * It stores job,id,the time of completion
 * the location of the jobs file
 * @author Bhakti Mehta
 */
public class CompletedJob {

    private final String id;

    private final long  completionTime;

    private final File jobsFile;


    public CompletedJob(String id, long completionTime, File jobsFile) {

        this.completionTime = completionTime;
        this.jobsFile = jobsFile;
        this.id = id;
    }

    public long getCompletionTime() {
        return completionTime;
    }

    public String getId() {
        return id;
    }

    public File getJobsFile() {
        return jobsFile;
    }
}

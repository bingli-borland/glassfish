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


package com.astra.enterprise.api.admin.progress;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlTransient;
import javax.xml.bind.annotation.XmlType;
import java.io.File;
import java.io.IOException;

/**
 * This class contains information related to a job which will be persisted to jobs.xml
 * @author Bhakti Mehta
 */
@XmlType
public class JobInfo  {

    @XmlElement
    public String jobId;
    @XmlElement
    public String jobName;
    @XmlElement
    public long commandExecutionDate;
    @XmlElement
    public String message;
    @XmlElement
    public String state;
    @XmlElement
    public String exitCode;
    @XmlElement
    public String user;
    @XmlTransient
    public File jobFile;
    @XmlElement
    public long commandCompletionDate;


    public JobInfo(String jobId,String jobName,long commandStartDate,String exitCode,String user,String message, File jobsFileLoc,String state,long commandCompletionDate) {
        this.jobId = jobId;
        this.jobName = jobName;
        this.commandExecutionDate = commandStartDate;
        this.exitCode = exitCode;
        this.user = user;
        this.message=message;
        this.jobFile = jobsFileLoc;
        this.state = state;
        this.commandCompletionDate = commandCompletionDate;
    }

    public JobInfo() {}

    public File getJobsFile() {
        return jobFile;
    }

    public void setJobsFile(File jobsFile) {
        this.jobFile = jobsFile;
    }


}


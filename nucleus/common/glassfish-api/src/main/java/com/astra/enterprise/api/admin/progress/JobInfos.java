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
import javax.xml.bind.annotation.XmlRootElement;
import java.util.ArrayList;
import java.util.List;

/**
 * This class contains information of all the jobs which will be
 * persisted to jobs.xml
 * @author Bhakti Mehta
 */
@XmlRootElement(name = "jobs")
public class JobInfos {
    private List<JobInfo> jobInfoList;


    @XmlElement(name = "job")
    public List<JobInfo> getJobInfoList() {

        return jobInfoList;
    }

    public void setJobInfoList(List<JobInfo> jobInfoList) {
        this.jobInfoList = jobInfoList;
    }

    public JobInfos() {
        jobInfoList = new ArrayList<JobInfo>();
    }
}

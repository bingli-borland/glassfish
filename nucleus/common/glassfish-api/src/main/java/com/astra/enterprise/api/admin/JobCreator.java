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

import javax.security.auth.Subject;

/**
 * This is the contract responsible for creating Job
 * @author Bhakti Mehta
 */
@Contract
public interface JobCreator {

    public Job createJob(String id,String scope , String name, Subject subject, boolean isManagedJob, ParameterMap parameters);

}


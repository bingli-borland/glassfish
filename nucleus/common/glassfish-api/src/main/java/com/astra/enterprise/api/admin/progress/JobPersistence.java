/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.api.admin.progress;


import org.jvnet.hk2.annotations.Contract;

/**
 *  A contract to persist jobs related information to files
 *
 **/

@Contract
public interface JobPersistence {

    public void persist(Object jobInfo);

}

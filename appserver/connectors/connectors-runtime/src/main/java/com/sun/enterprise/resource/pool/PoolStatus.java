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


package com.sun.enterprise.resource.pool;


import com.astra.enterprise.resourcebase.resources.api.PoolInfo;

/**
 * Reflects the current status of the Connection Pool. This class is used to 
 * get the status of the pool specifically the number of connections free or 
 * used.
 * 
 * @author Shalini M
 */
public class PoolStatus {

    private PoolInfo poolInfo;
    
    //Number of free connections in the pool
    private int numConnFree;
    
    //Number of connections in the pool that are being used currently.
    private int numConnUsed;

    public int getNumConnFree() {
        return numConnFree;
    }

    public void setNumConnFree(int numConnFree) {
        this.numConnFree = numConnFree;
    }

    public int getNumConnUsed() {
        return numConnUsed;
    }

    public void setNumConnUsed(int numConnUsed) {
        this.numConnUsed = numConnUsed;
    }

    public PoolInfo getPoolInfo() {
        return poolInfo;
    }

    public void setPoolInfo(PoolInfo poolInfo) {
        this.poolInfo = poolInfo;
    }

    public PoolStatus(PoolInfo poolInfo) {
        this.poolInfo = poolInfo;
    }
}

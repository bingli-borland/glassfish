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


package com.astra.enterprise.loadbalancer.admin.cli.reader.api;

/**
 * Provides cluster information relavant to Load balancer tier.
 *
 * @author Satish Viswanatham
 */
public interface ClusterReader extends BaseReader {

    /**
     * Get the name of the cluster
     *
     * @return String   name of the cluster
     */
    public String getName() throws LbReaderException;

    /**
     * Get the instance readers in the cluster
     *
     * @return InstanceReader[]   array of instance readers in the cluser
     */
    public InstanceReader[] getInstances() throws LbReaderException;

    /**
     * Returns the health checker for the cluster
     *
     * @return HealthCheckerReader health checker information for the cluster
     */
    public HealthCheckerReader getHealthChecker() throws LbReaderException;

    /**
     * Returns all the web modules in the cluster
     *
     * @return WebModuleReader[]    array of web module readers in the cluster
     */
    public WebModuleReader[] getWebModules() throws LbReaderException;

    /**
     * Returns the lb policy
     *
     * @return LbPolicy    String 
     */
    public String getLbPolicy() throws LbReaderException;

    /**
     * Returns the lb policy module
     *
     * @return LbPolicyModule    String 
     */
    public String getLbPolicyModule() throws LbReaderException;
}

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


package com.sun.appserv.connectors.internal.api;

import org.jvnet.hk2.annotations.Contract;

import javax.transaction.Transaction;


/**
 * TransactedPoolManager manages jdbc and connector connection pool
 * @author Jagadish Ramu
 */
@Contract
public interface TransactedPoolManager {

    /**
     * Indicate that a resource is enlisted.
     * @param tran Transaction to which the resource is enlisted
     * @param res Resource that is enlisted
     * @throws IllegalStateException when unable to enlist the resource
     */
    void resourceEnlisted(Transaction tran, ResourceHandle res) throws IllegalStateException;

    /**
     * registers the provided resource with the component & enlists the resource in the transaction
     * @param handle resource-handle
     * @throws PoolingException when unable to register the resource
     */
    void registerResource(ResourceHandle handle) throws PoolingException;

    /**
     * unregisters the resource from the component and delists the resource from the transaction
     * @param resource resource-handle
     * @param xaresFlag
     */
    void unregisterResource(ResourceHandle resource, int xaresFlag);
}


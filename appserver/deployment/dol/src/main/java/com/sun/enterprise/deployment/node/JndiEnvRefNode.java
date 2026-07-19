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


package com.sun.enterprise.deployment.node;

import org.jvnet.hk2.annotations.Contract;

/**
 * This interface will specify methods  which will be implemented by the
 * module specific services for reading/writing deployment descriptors.
 * @author Bhakti Mehta
 */
@Contract
public interface JndiEnvRefNode<T> extends SubNode<T> {


}    

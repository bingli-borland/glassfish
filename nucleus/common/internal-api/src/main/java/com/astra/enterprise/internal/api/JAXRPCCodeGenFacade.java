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


package com.astra.enterprise.internal.api;

import com.astra.enterprise.api.deployment.DeploymentContext;
import org.glassfish.hk2.api.ServiceLocator;
import org.jvnet.hk2.annotations.Contract;

/**
 * This interface acts as a facade
 * for generating all non portable
 * jax-rpc artifacts for a single .ear or standalone module
 * It will be used for webservice clients
 *
 * @author Bhakti Mehta
 *
 */
@Contract
public interface JAXRPCCodeGenFacade {

     public void run(ServiceLocator habitat, DeploymentContext context, String cp, boolean processServiceReferences) throws Exception ;


}

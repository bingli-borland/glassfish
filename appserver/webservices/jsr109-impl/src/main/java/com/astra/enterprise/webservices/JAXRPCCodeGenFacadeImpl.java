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


package com.astra.enterprise.webservices;

import com.astra.enterprise.api.deployment.DeploymentContext;
import com.astra.enterprise.webservices.codegen.JaxRpcCodegenFactory;
import org.glassfish.hk2.api.ServiceLocator;
import com.astra.enterprise.internal.api.JAXRPCCodeGenFacade;
import org.jvnet.hk2.annotations.Service;

/**
 * This class is responsible for generating all non portable
 * jax-rpc artifacts for a single .ear or standalone module
 * It will be used for webservice clients
 *
 * @author Bhakti Mehta
 */
@Service
public class JAXRPCCodeGenFacadeImpl implements JAXRPCCodeGenFacade {

public void run(ServiceLocator habitat, DeploymentContext context, String cp, boolean processServiceReferences) throws Exception {
    JaxRpcCodegenFactory.newInstance().getAdapter(processServiceReferences).run(habitat, context,cp);
}

}

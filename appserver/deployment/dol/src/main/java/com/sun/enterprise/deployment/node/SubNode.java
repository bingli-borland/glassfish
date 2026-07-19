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
import org.w3c.dom.Node;

/**
 * This is the base interface for the JndiEnvRefNodes like ServiceReferenceNode so that
 * the implementation can lie in their respective modules
 * @author Bhakti Mehta
 */

@Contract
public interface SubNode<T> {

  public Node writeDeploymentDescriptor( Node parentNode,T next);

  public String getTagName();

  public T getDescriptor();
}    

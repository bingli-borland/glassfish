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


package com.sun.enterprise.connectors.inbound;

import com.sun.enterprise.connectors.ActiveResourceAdapter;
import com.sun.enterprise.deployment.EjbMessageBeanDescriptor;
import com.sun.enterprise.deployment.runtime.BeanPoolDescriptor;
import com.sun.appserv.connectors.internal.api.ConnectorRuntimeException;

import javax.resource.spi.ActivationSpec;


public interface ActiveInboundResourceAdapter extends ActiveResourceAdapter {

    /**
     * Adds endpoint factory information.
     *
     * @param id   Unique identifier of the endpoint factory.
     * @param info <code>MessageEndpointFactoryInfo</code> object.
     */
    public void addEndpointFactoryInfo(String id, MessageEndpointFactoryInfo info) ;

    /**
     * Removes information about an endpoint factory
     *
     * @param id Unique identifier of the endpoint factory to be
     *           removed.
     */
    public void removeEndpointFactoryInfo(String id);

    /**
     * Returns information about endpoint factory.
     *
     * @param id Id of the endpoint factory.
     * @return <code>MessageEndpointFactoryIndo</code> object.
     */
    MessageEndpointFactoryInfo getEndpointFactoryInfo(String id);


    /**
     * update MDB container runtime properties
     * @param descriptor_ MessageBean Descriptor
     * @param poolDescriptor Bean pool descriptor
     * @throws ConnectorRuntimeException
     */
    public void updateMDBRuntimeInfo(EjbMessageBeanDescriptor descriptor_,
           BeanPoolDescriptor poolDescriptor) throws ConnectorRuntimeException ;


    /**
     * validate the activation-spec
     * @param spec activation-spec
     */
    public void validateActivationSpec(ActivationSpec spec);
}

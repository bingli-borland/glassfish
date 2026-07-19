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

import com.sun.enterprise.deployment.EjbMessageBeanDescriptor;
import com.sun.appserv.connectors.internal.api.ConnectorRuntime;
import com.astra.enterprise.ejb.spi.MessageBeanClientFactory;
import com.astra.enterprise.ejb.spi.MessageBeanClient;
import org.jvnet.hk2.annotations.Service;

import javax.inject.Inject;

/**
 * MessageBeanClientFactory for connector message bean clients.
 *
 * @author Qingqing Ouyang
 */
@Service(name="ConnectorMessageBeanClientFactory") //name by which MDB container will refer connectors impl.
public final class ConnectorMessageBeanClientFactory
        implements MessageBeanClientFactory {

    @Inject
    private ConnectorRuntime runtime; //initialize connector-runtime if already not done

    /**
     * Creates a <code>ConnectorMessageBeanClient</code>
     *
     * @param descriptor <code>EjbMessageBeanDescriptor.
     * @return <code>ConnectorMessageBeanClient<code>
     */
    public MessageBeanClient createMessageBeanClient(EjbMessageBeanDescriptor descriptor) {
        return new ConnectorMessageBeanClient(descriptor);
    }
}

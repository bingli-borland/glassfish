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

import javax.resource.spi.ActivationSpec;
import javax.resource.spi.endpoint.MessageEndpointFactory;

/**
 * An instance of this class keeps <code> ActivationSpec <code>
 * and <code>MessageEndPointFactory</code> related to a endpoint
 * activation.
 *
 * @author Qingqing Ouyang
 */
public final class MessageEndpointFactoryInfo {
    //@@@ should we include name of the MDB here?

    private final MessageEndpointFactory factory_;
    private final ActivationSpec as_;

    /**
     * @param fac <code>MessageEndpointFactory</code>
     * @param as  <code>ActivationSpec</code>
     */
    MessageEndpointFactoryInfo(MessageEndpointFactory fac, ActivationSpec as) {
        factory_ = fac;
        as_ = as;
    }

    /**
     * @return <code> MessageEndpointFactory</code> object.
     */
    public MessageEndpointFactory getEndpointFactory() {
        return this.factory_;
    }

    /**
     * @return <code>ActivationSpec</code> object.
     */
    public ActivationSpec getActivationSpec() {
        return this.as_;
    }
}

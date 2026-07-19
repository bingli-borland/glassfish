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


package com.sun.enterprise.deployment.util;

import com.sun.enterprise.deployment.ConnectorDescriptor;
import com.sun.enterprise.deployment.BundleDescriptor;

/**
 * This class validates a connector descriptor
 *
 */
public class ConnectorValidator extends ComponentValidator implements ConnectorVisitor {
    public ConnectorValidator() {
    }

    public void accept (BundleDescriptor descriptor) {
        if (descriptor instanceof ConnectorDescriptor) {
            ConnectorDescriptor connectorDesc = (ConnectorDescriptor)descriptor;
            accept(connectorDesc);
        }
    }

    /**
     * visits a connector descriptor
     * @param connDesc connector descriptor
     */
    public void accept(ConnectorDescriptor connDesc) {
    }
}

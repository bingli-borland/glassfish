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


package com.astra.enterprise.admin.amx.j2ee;

import javax.management.ObjectName;
import com.astra.enterprise.admin.amx.annotation.Description;
import com.astra.enterprise.admin.amx.annotation.ManagedAttribute;

/**
 */
public interface J2EEDeployedObject extends J2EEManagedObject, StateManageable
{

    /**
    The deploymentDescriptor string must contain the original XML
    deployment descriptor that was created for this module during
    the deployment process.
    <p>
    Note that the Attribute name is case-sensitive
    "deploymentDescriptor" as defined by JSR 77.
     */
    @ManagedAttribute
    public String getdeploymentDescriptor();

    /**
    The J2EEServer this module is deployed on.
    Get the ObjectNames, as String.
    <p>
    Note that the Attribute name is case-sensitive
    "server" as defined by JSR 77.

    @return the ObjectName of the server, as a String
     */
    @ManagedAttribute
    public String getserver();

 	@ManagedAttribute
    @Description( "Get the ObjectName of the corresponding config MBean, if any" )
    public ObjectName getCorrespondingConfig();
}

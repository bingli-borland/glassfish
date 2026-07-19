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
import com.astra.enterprise.admin.amx.core.AMXMBeanMetadata;


/**
	J2EEResource is the base model for all J2EE resources.
	J2EE resources are resources utilized by the J2EE core
	server to provide the J2EE standard services required by
	the J2EE platform architecture.
 */
@AMXMBeanMetadata(leaf=true)
public interface J2EEResource extends J2EEManagedObject
{
 	@ManagedAttribute
    @Description( "Get the ObjectName of the corresponding config MBean, if any" )
    public ObjectName getCorrespondingConfig();
    
 	@ManagedAttribute
    @Description( "Get the ObjectName of the corresponding config resource-ref" )
    public ObjectName getCorrespondingRef();
}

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


package com.astra.enterprise.admin.amx.impl.j2ee;

import com.astra.enterprise.admin.amx.j2ee.ResourceAdapter;

import javax.management.ObjectName;
import com.astra.enterprise.admin.amx.j2ee.J2EEManagedObject;

public final class ResourceAdapterImpl extends J2EEManagedObjectImplBase {
    public static final Class<? extends J2EEManagedObject> INTF = ResourceAdapter.class;

    public ResourceAdapterImpl(final ObjectName parentObjectName, final Metadata meta) {
        super(parentObjectName, meta, INTF);
    }
    
    /*
    public String getjcaResource()
    {
        final ObjectName objectName = child( J2EETypes.JCA_RESOURCE );
        // required, but play defense anyway
        return objectName == null ? null : objectName.toString();
    }
    
    @Override
    protected void registerChildren()
    {
        super.registerChildren();
        
        // register a JDBCDataSource as per JSR 77 spec requirements.  We have only one.
        final JCAResourceImpl impl = new JCAResourceImpl( getObjectName(), defaultChildMetadata());
        ObjectName dataSourceON = new ObjectNameBuilder( getMBeanServer(), getObjectName()).buildChildObjectName(J2EETypes.JCA_RESOURCE, getName() );
        dataSourceON = registerChild( dataSourceImpl, dataSourceON );
    }
    */
}




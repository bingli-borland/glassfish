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

import com.astra.enterprise.admin.amx.j2ee.JDBCDataSource;

import javax.management.ObjectName;
import com.astra.enterprise.admin.amx.j2ee.J2EEManagedObject;
import com.astra.enterprise.admin.amx.j2ee.J2EETypes;
import com.astra.enterprise.admin.amx.impl.util.ObjectNameBuilder;

public final class JDBCDataSourceImpl extends J2EEManagedObjectImplBase {
    public static final Class<? extends J2EEManagedObject> INTF = JDBCDataSource.class;

    public JDBCDataSourceImpl(final ObjectName parentObjectName, final Metadata meta) {
        super(parentObjectName, meta, INTF);
    }
    
    public String getjdbcDriver()
    {
        final ObjectName objectName = child( J2EETypes.JDBC_DRIVER );
        
        return objectName == null ? null : objectName.toString();
    }
    
    @Override
    protected void registerChildren()
    {
        super.registerChildren();
        
        // register a JDBCDriver as per JSR 77 spec requirements.  We have only one.
        final JDBCDriverImpl driverImpl = new JDBCDriverImpl( getObjectName(), defaultChildMetadata() );
        ObjectName driverON = new ObjectNameBuilder( getMBeanServer(), getObjectName()).buildChildObjectName(J2EETypes.JDBC_DRIVER, getName());
        registerChild( driverImpl, driverON );
    }

}

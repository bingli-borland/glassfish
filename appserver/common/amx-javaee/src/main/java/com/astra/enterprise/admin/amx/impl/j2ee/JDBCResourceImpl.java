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

import com.astra.enterprise.admin.amx.j2ee.JDBCResource;

import javax.management.ObjectName;
import com.astra.enterprise.admin.amx.impl.util.ObjectNameBuilder;
import com.astra.enterprise.admin.amx.j2ee.J2EETypes;
import com.astra.enterprise.admin.amx.j2ee.JDBCDataSource;

public final class JDBCResourceImpl extends J2EEResourceImplBase {
    public static final Class<JDBCResource> INTF = JDBCResource.class;

    public JDBCResourceImpl(
            final ObjectName parentObjectName, final Metadata meta) {
        super(parentObjectName, meta, INTF);
    }

    public String[] getjdbcDataSources() {
        return getChildrenAsStrings( J2EETypes.JDBC_DATA_SOURCE );
    }
    
    @Override
    protected void registerChildren()
    {
        super.registerChildren();
        
        // register a JDBCDataSource as per JSR 77 spec requirements.  We have only one.
        final JDBCDataSourceImpl dataSourceImpl = new JDBCDataSourceImpl( getObjectName(), defaultChildMetadata());
        ObjectName dataSourceON = new ObjectNameBuilder( getMBeanServer(), getObjectName()).buildChildObjectName(J2EETypes.JDBC_DATA_SOURCE, getName() );
        registerChild( dataSourceImpl, dataSourceON );
    }
}

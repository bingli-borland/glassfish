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


package com.astra.enterprise.jdbcruntime;

import javax.naming.NamingException;
import javax.sql.DataSource;
import com.astra.enterprise.api.naming.DefaultResourceProxy;
import com.astra.enterprise.api.naming.NamedNamingObjectProxy;
import com.astra.enterprise.api.naming.NamespacePrefixes;
import org.jvnet.hk2.annotations.Service;

/**
 * Naming Object Proxy to handle the Default Data Source.
 * Maps to a pre-configured data source, when binding for
 * a datasource reference is absent in the @Resource annotation.
 *
 * @author Shalini M
 */
@Service
@NamespacePrefixes({DefaultDataSource.DEFAULT_DATASOURCE})
public class DefaultDataSource implements NamedNamingObjectProxy, DefaultResourceProxy {

    static final String DEFAULT_DATASOURCE = "java:comp/DefaultDataSource";
    static final String DEFAULT_DATASOURCE_PHYS = "jdbc/__default";
    private DataSource dataSource;

    @Override
    public Object handle(String name) throws NamingException {
        if(dataSource == null) {
            javax.naming.Context ctx = new javax.naming.InitialContext();
            // cache the datasource to avoid JNDI lookup overheads
            dataSource = (DataSource)ctx.lookup(DEFAULT_DATASOURCE_PHYS);
        }
        return dataSource;
    }

    @Override
    public String getPhysicalName() {
        return DEFAULT_DATASOURCE_PHYS;
    }

    @Override
    public String getLogicalName() {
        return DEFAULT_DATASOURCE;
    }
}

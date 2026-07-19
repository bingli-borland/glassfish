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


package com.astra.enterprise.jdbcruntime.service;

import com.sun.appserv.connectors.internal.api.ConnectorRuntimeException;
import com.sun.appserv.connectors.internal.api.ConnectorsUtil;
import com.sun.enterprise.connectors.ConnectorRuntime;
import com.sun.enterprise.connectors.util.ResourcesUtil;
import com.astra.enterprise.jdbc.config.JdbcResource;
import com.astra.enterprise.resourcebase.resources.api.ResourceInfo;

import javax.sql.DataSource;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.util.logging.Logger;

public class JdbcDataSource implements DataSource {
    private ResourceInfo resourceInfo;
    private PrintWriter logWriter;
    private int loginTimeout;

    public void setResourceInfo(ResourceInfo resourceInfo) throws ConnectorRuntimeException {
        validateResource(resourceInfo);
        this.resourceInfo = resourceInfo;
    }

    private void validateResource(ResourceInfo resourceInfo) throws ConnectorRuntimeException {
        ResourcesUtil resourcesUtil = ResourcesUtil.createInstance();
        String jndiName = resourceInfo.getName();
        String suffix = ConnectorsUtil.getValidSuffix(jndiName);

        if(suffix != null){
            //Typically, resource is created without suffix. Try without suffix.
            String tmpJndiName = jndiName.substring(0, jndiName.lastIndexOf(suffix));
            if(resourcesUtil.getResource(tmpJndiName, resourceInfo.getApplicationName(),
                    resourceInfo.getModuleName(), JdbcResource.class) != null){
                return;
            }
        }

        if(resourcesUtil.getResource(resourceInfo, JdbcResource.class) == null){
            throw new ConnectorRuntimeException("Invalid resource : " + resourceInfo);
        }
    }

    public Connection getConnection() throws SQLException {
        return ConnectorRuntime.getRuntime().getConnection(resourceInfo);
    }

    public Connection getConnection(String username, String password) throws SQLException {
        return ConnectorRuntime.getRuntime().getConnection(resourceInfo, username, password);
    }

    public PrintWriter getLogWriter() throws SQLException {
        return logWriter;
    }

    public void setLogWriter(PrintWriter out) throws SQLException {
       this.logWriter = out;
    }

    public void setLoginTimeout(int seconds) throws SQLException {
       loginTimeout = seconds;
    }

    public int getLoginTimeout() throws SQLException {
        return loginTimeout;
    }
    public boolean isWrapperFor(Class<?> iface) throws SQLException{
       throw new SQLException("Not supported operation");
    }
    public <T> T unwrap(Class<T> iface) throws SQLException{
       throw new SQLException("Not supported operation");
    }

    public Logger getParentLogger() throws SQLFeatureNotSupportedException {
        throw new SQLFeatureNotSupportedException("Not supported operation");
    }
}

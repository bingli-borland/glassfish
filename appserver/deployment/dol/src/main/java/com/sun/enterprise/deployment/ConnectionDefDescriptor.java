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


package com.sun.enterprise.deployment;

import com.astra.enterprise.deployment.common.Descriptor;

import java.util.Set;

/**
 * Deployment Information for connection-definition
 *
 * <!ELEMENT connection-definition (
 * managedconnectionfactory-class, connectionfactory-intf,
 * connection-intf, config-property*, connectionfactory-impl, connection-impl
 * )>
 *
 * @author Sheetal Vartak
 */
public class ConnectionDefDescriptor extends Descriptor
{
    
    private String managedConnectionFactoryImpl = "";
    private Set configProperties;
    private String connectionIntf = "";
    private String connectionImpl = "";
    private String connectionfactoryImpl = "";
    private String connectionfactoryIntf = "";

    public ConnectionDefDescriptor () 
    {
        configProperties    = new OrderedSet();
    }

    /** 
     * Gets the value of ManagedconnectionFactoryImpl
     */
    public String getManagedConnectionFactoryImpl() 
    {
        return managedConnectionFactoryImpl;
    }
    
    /** 
     * Sets the value of ManagedconnectionFactoryImpl
     */
    public void setManagedConnectionFactoryImpl(String managedConnectionFactoryImpl) 
    {
        this.managedConnectionFactoryImpl = managedConnectionFactoryImpl;
    }

    /** 
     * Set of ConnectorConfigProperty
     */
    public Set getConfigProperties() 
    {
        return configProperties;
    }
      
    /** 
     * Add a configProperty to the set
     */
    public void addConfigProperty(ConnectorConfigProperty configProperty)
    {
	configProperties.add(configProperty);
    }

    /** 
     * Add a configProperty to the set
     */ 
    public void removeConfigProperty(ConnectorConfigProperty configProperty)
    {
	configProperties.remove(configProperty);
    }
    
    /**
     * Get connection factory impl
     */
    public String getConnectionFactoryImpl()
    {
        return connectionfactoryImpl;
    }

    /** 
     * set connection factory impl 
     */
    public void setConnectionFactoryImpl(String cf) 
    {
	connectionfactoryImpl = cf;
    }

    /**
     * Get connection factory intf
     */
    public String getConnectionFactoryIntf()
    {
        return connectionfactoryIntf;
    }

    /** 
     * set connection factory intf
     */
    public void setConnectionFactoryIntf(String cf) 
    {
	connectionfactoryIntf = cf;
    }

    /**
     * Get connection intf
     */
    public String getConnectionIntf()
    {
        return connectionIntf;
    }

    /** 
     * set connection intf
     */
    public void setConnectionIntf(String con) 
    {
	connectionIntf = con;
    }

    /**
     * Get connection impl
     */
    public String getConnectionImpl()
    {
        return connectionImpl;
    }

    /** 
     * set connection intf
     */
    public void setConnectionImpl(String con) 
    {
	connectionImpl = con;
    }

 }

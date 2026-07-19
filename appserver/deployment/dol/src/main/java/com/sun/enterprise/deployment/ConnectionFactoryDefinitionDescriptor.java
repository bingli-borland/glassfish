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

import com.sun.enterprise.deployment.util.DOLUtils;
import javax.resource.spi.TransactionSupport.TransactionSupportLevel;

import static com.astra.enterprise.deployment.common.JavaEEResourceType.*;

/**
 * @author Dapeng Hu
 */
public class ConnectionFactoryDefinitionDescriptor extends AbstractConnectorResourceDescriptor {
    private static final long serialVersionUID = 9173518958930316558L;

    // the <description> element will be processed by base class
    private String interfaceName;
    private String transactionSupport=TransactionSupportLevel.NoTransaction.toString();
    private boolean isTransactionSupportSet = false;
    private int maxPoolSize=-1;
    private int minPoolSize=-1;
    
	public ConnectionFactoryDefinitionDescriptor() {
        super();
        setResourceType(CFD);
	}
	
	public String getInterfaceName() {
		return interfaceName;
	}

	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
    }

    public String getTransactionSupport() {
        return transactionSupport;
    }

    public void setTransactionSupport( String transactionSupport) {
        isTransactionSupportSet=true;
        this.transactionSupport = transactionSupport;
    }

    public int getMaxPoolSize() {
        return maxPoolSize;
    }

    public void setMaxPoolSize(int maxPoolSize) {
        this.maxPoolSize = maxPoolSize;
    }

    public int getMinPoolSize() {
        return minPoolSize;
    }

    public void setMinPoolSize(int minPoolSize) {
        this.minPoolSize = minPoolSize;
    }

    public boolean isTransactionSupportSet() {
        return isTransactionSupportSet;
    }

    public void addConnectionFactoryPropertyDescriptor(ResourcePropertyDescriptor propertyDescriptor){
        getProperties().put(propertyDescriptor.getName(), propertyDescriptor.getValue());
    }

    public boolean isConflict(ConnectionFactoryDefinitionDescriptor other) {
        return (getName().equals(other.getName())) &&
            !(
                DOLUtils.equals(getInterfaceName(), other.getInterfaceName()) &&
                DOLUtils.equals(getResourceAdapter(), other.getResourceAdapter()) &&
                DOLUtils.equals(getTransactionSupport(), other.getTransactionSupport()) &&
                DOLUtils.equals(getMaxPoolSize(), other.getMaxPoolSize()) &&
                DOLUtils.equals(getMinPoolSize(), other.getMinPoolSize()) &&
                getProperties().equals(other.getProperties())
            );
    }
}

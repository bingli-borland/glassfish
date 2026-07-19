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

import static com.astra.enterprise.deployment.common.JavaEEResourceType.JMSDD;

public class JMSDestinationDefinitionDescriptor extends AbstractConnectorResourceDescriptor {

    private static final long serialVersionUID = 6874534064049457633L;

    // the <description> element will be processed by base class
    private String interfaceName;
    private String className;
    private String destinationName;

    public JMSDestinationDefinitionDescriptor() {
        super();
        super.setResourceType(JMSDD);
    }

    public String getInterfaceName() {
        return interfaceName;
    }

    public void setInterfaceName(String interfaceName) {
        this.interfaceName = interfaceName;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getDestinationName() {
        return destinationName;
    }

    public void setDestinationName(String destinationName) {
        this.destinationName = destinationName;
    }

    public void addJMSDestinationPropertyDescriptor(ResourcePropertyDescriptor propertyDescriptor){
        getProperties().put(propertyDescriptor.getName(), propertyDescriptor.getValue());
    }

    public boolean isConflict(JMSDestinationDefinitionDescriptor other) {
        return (getName().equals(other.getName())) &&
            !(
                DOLUtils.equals(getInterfaceName(), other.getInterfaceName()) &&
                DOLUtils.equals(getClassName(), other.getClassName()) &&
                DOLUtils.equals(getResourceAdapter(), other.getResourceAdapter()) &&
                DOLUtils.equals(getDestinationName(), other.getDestinationName()) &&
                getProperties().equals(other.getProperties())
            );
    }
}

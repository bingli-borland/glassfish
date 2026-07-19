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


package com.sun.enterprise.config.serverbeans;

import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.Element;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.ConfigBeanProxy;

import java.beans.PropertyVetoException;
import java.util.List;

import com.astra.enterprise.api.admin.config.PropertiesDesc;
import org.jvnet.hk2.config.types.Property;
import org.jvnet.hk2.config.types.PropertyBag;

import com.astra.enterprise.quality.ToDo;

import javax.validation.constraints.NotNull;


/**
 * Connects a specific listener class with specific managed objects  
 */

/* @XmlType(name = "", propOrder = {
    "property"
}) */

@Configured
public interface ListenerConfig extends ConfigBeanProxy, PropertyBag {

    /**
     * Gets the value of the listenerClassName property.
     *
     * The name of a class that can act as a listener for alerts.
     * Non-empty string containing a Java class name.
     * 
     * @return possible object is
     *         {@link String }
     */
    @Attribute(key=true)
    @NotNull
    String getListenerClassName();

    /**
     * Sets the value of the listenerClassName property.
     *
     * @param value allowed object is
     *              {@link String }
     */
    void setListenerClassName(String value) throws PropertyVetoException;

    /**
     * Gets the value of the subscribeListenerWith property.
     *
     * A list of managed object names that the listener should be subscribed to.
     * A non-empty, comma separated list.
     * 
     * @return possible object is
     *         {@link String }
     */
    @Attribute
    @NotNull
    String getSubscribeListenerWith();

    /**
     * Sets the value of the subscribeListenerWith property.
     *
     * @param value allowed object is
     *              {@link String }
     */
    void setSubscribeListenerWith(String value) throws PropertyVetoException;
    
    /**
    	Properties as per {@link org.jvnet.hk2.config.types.PropertyBag}
     */
    @ToDo(priority=ToDo.Priority.IMPORTANT, details="Provide PropertyDesc for legal props" )
    @PropertiesDesc(props={})
    @Element
    List<Property> getProperty();
}

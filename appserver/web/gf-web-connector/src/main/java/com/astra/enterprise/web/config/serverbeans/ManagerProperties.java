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


package com.astra.enterprise.web.config.serverbeans;

import java.beans.PropertyVetoException;
import java.util.List;
import javax.validation.constraints.Max;
import com.astra.enterprise.api.admin.config.PropertiesDesc;
import com.astra.enterprise.quality.ToDo;
import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.Element;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.types.Property;
import org.jvnet.hk2.config.types.PropertyBag;

/**
 *
 */

/* @XmlType(name = "", propOrder = {
    "property"
}) */

@Configured
public interface ManagerProperties extends ConfigBeanProxy, PropertyBag {


    /**
     * Gets the value of the sessionFileName property.
     *
     * @return possible object is
     *         {@link String }
     */
    @Attribute
    public String getSessionFileName();

    /**
     * Sets the value of the sessionFileName property.
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setSessionFileName(String value) throws PropertyVetoException;

    /**
     * Gets the value of the reapIntervalInSeconds property.
     *
     * @return possible object is
     *         {@link String }
     */
    @Attribute(defaultValue="60",dataType=Integer.class)
    public String getReapIntervalInSeconds();

    /**
     * Sets the value of the reapIntervalInSeconds property.
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setReapIntervalInSeconds(String value) throws PropertyVetoException;

    /**
     * Gets the value of the maxSessions property.
     *
     * @return possible object is
     *         {@link String }
     */
    @Attribute(defaultValue="-1")
    @Max(value=Integer.MAX_VALUE)
    public String getMaxSessions();

    /**
     * Sets the value of the maxSessions property.
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setMaxSessions(String value) throws PropertyVetoException;

    /**
     * Gets the value of the sessionIdGeneratorClassname property.
     *
     * @return possible object is
     *         {@link String }
     */
    @Attribute
    public String getSessionIdGeneratorClassname();

    /**
     * Sets the value of the sessionIdGeneratorClassname property.
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setSessionIdGeneratorClassname(String value) throws PropertyVetoException;
    
    
    /**
    	Properties as per {@link org.jvnet.hk2.config.types.PropertyBag}
     */
    @ToDo(priority=ToDo.Priority.IMPORTANT, details="Provide PropertyDesc for legal props" )
    @PropertiesDesc(props={})
    @Element
    List<Property> getProperty();
}

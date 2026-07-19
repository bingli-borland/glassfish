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

import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.Element;

/**
 * Corresponds to the context-param element for customizing the configuration
 * of web apps.
 * 
 * @author tjquinn
 */
@Configured
public interface ContextParam extends ConfigBeanProxy {
    
    /**
     * Returns the context-param description.
     * @return description
     */
    @Element
    public String getDescription();
    
    /**
     * Sets the context-param description.
     * @param value new description value
     */
    public void setDescription(String value);
    
    /**
     * Returns the context-param parameter name.
     * @return parameter name
     */
    @Element(required=true,key=true)
    public String getParamName();
    
    /**
     * Sets the context-param parameter name.
     * @param value
     */
    public void setParamName(String value);
    
    /**
     * Returns the context-param parameter value.
     * @return parameter value
     */
    @Element
    public String getParamValue();
    
    /**
     * Sets the context-param parameter value.
     * @param value new value
     */
    public void setParamValue(String value);

    @Attribute(dataType=Boolean.class, defaultValue="false")
    public String getIgnoreDescriptorItem();
    public void setIgnoreDescriptorItem(String value);

}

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


package com.astra.enterprise.connectors.config;

import com.sun.enterprise.config.serverbeans.*;
import com.astra.enterprise.resourcebase.resources.ResourceDeploymentOrder;
import com.astra.enterprise.resourcebase.resources.ResourceTypeOrder;
import org.jvnet.hk2.config.*;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.beans.PropertyVetoException;
import java.util.List;

@Configured
@ResourceTypeOrder(deploymentOrder= ResourceDeploymentOrder.WORKSECURITYMAP_RESOURCE)
public interface WorkSecurityMap  extends /*Named,*/ ConfigBeanProxy, Resource {

    /**
     * Gets the value of the enabled property.
     *
     * @return possible object is
     *         {@link String }
     */
    @Attribute (defaultValue="true",dataType=Boolean.class)
    String getEnabled();

    /**
     * Sets the value of the enabled property.
     *
     * @param value allowed object is
     *              {@link String }
     */
    void setEnabled(String value) throws PropertyVetoException;

    /**
     * Gets the value of the description property.
     *
     * @return possible object is
     *         {@link String }
     */
    @Attribute
    String getDescription();

    /**
     * Sets the value of the description property.
     *
     * @param value allowed object is
     *              {@link String }
     */
    void setDescription(String value) throws PropertyVetoException;


    /**
     * Gets the value of the ra name
     *
     * @return possible object is
     *         {@link String }
     */
    @Attribute
    @NotNull
    @Pattern(regexp="[^',][^',\\\\]*")
    public String getResourceAdapterName();

    /**
     * Sets the value of the ra name
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setResourceAdapterName(String value) throws PropertyVetoException;

    /**
     * Gets the group map
     * @return group map
     *
     */
    @Element
    @NotNull
    public List<GroupMap> getGroupMap();

    /**
     * gets the principal map
     * @return principal map
     */
    @Element
    @NotNull
    public List<PrincipalMap> getPrincipalMap();

    /**
     *  Name of the configured object
     *
     * @return name of the configured object
     */
    @Attribute(required=true, key=true)
    @Pattern(regexp="[^',][^',\\\\]*")
    @NotNull
    public String getName();

    public void setName(String value) throws PropertyVetoException;

    @DuckTyped
    String getIdentity();

    class Duck {
        public static String getIdentity(WorkSecurityMap wsm){
            return ("resource-adapter : " + wsm.getResourceAdapterName()
                    + " : security-map : " +  wsm.getName());
        }
    }
}

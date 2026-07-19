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

import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.Element;
import org.jvnet.hk2.config.ConfigBeanProxy;

import java.beans.PropertyVetoException;
import java.io.Serializable;
import javax.validation.constraints.NotNull;


/**
 *
 */

/* @XmlType(name = "", propOrder = {
    "managerProperties",
    "storeProperties"
}) */

@Configured
public interface SessionManager extends ConfigBeanProxy  {

    /**
     * Gets the value of the managerProperties property.
     *
     * @return possible object is
     *         {@link ManagerProperties }
     */
    @Element
    @NotNull
    public ManagerProperties getManagerProperties();

    /**
     * Sets the value of the managerProperties property.
     *
     * @param value allowed object is
     *              {@link ManagerProperties }
     */
    public void setManagerProperties(ManagerProperties value) throws PropertyVetoException;

    /**
     * Gets the value of the storeProperties property.
     *
     * @return possible object is
     *         {@link StoreProperties }
     */
    @Element
    @NotNull
    public StoreProperties getStoreProperties();

    /**
     * Sets the value of the storeProperties property.
     *
     * @param value allowed object is
     *              {@link StoreProperties }
     */
    public void setStoreProperties(StoreProperties value) throws PropertyVetoException;



}

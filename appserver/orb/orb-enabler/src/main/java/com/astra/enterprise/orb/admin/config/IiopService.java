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


package com.astra.enterprise.orb.admin.config;

import com.sun.enterprise.config.serverbeans.SslClientConfig;
import com.astra.enterprise.api.admin.config.ConfigExtension;
import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.Element;
import org.jvnet.hk2.config.ConfigBeanProxy;

import java.beans.PropertyVetoException;
import java.util.List;


/* @XmlType(name = "", propOrder = {
    "orb",
    "sslClientConfig",
    "iiopListener"
}) */

@Configured
//@CustomConfiguration(baseConfigurationFileName = "iiop-module-conf.xml")
//@HasCustomizationTokens
public interface IiopService extends ConfigBeanProxy, ConfigExtension   {


    /**
     * Gets the value of the clientAuthenticationRequired property.
     *
     * @return possible object is
     *         {@link String }
     */
    @Attribute (defaultValue="false",dataType=Boolean.class)
    public String getClientAuthenticationRequired();

    /**
     * Sets the value of the clientAuthenticationRequired property.
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setClientAuthenticationRequired(String value) throws PropertyVetoException;

    /**
     * Gets the value of the orb property.
     *
     * @return possible object is
     *         {@link Orb }
     */
    @Element(required=true)
    public Orb getOrb();

    /**
     * Sets the value of the orb property.
     *
     * @param value allowed object is
     *              {@link Orb }
     */
    public void setOrb(Orb value) throws PropertyVetoException;

    /**
     * Gets the value of the sslClientConfig property.
     *
     * @return possible object is
     *         {@link SslClientConfig }
     */
    @Element
    public SslClientConfig getSslClientConfig();

    /**
     * Sets the value of the sslClientConfig property.
     *
     * @param value allowed object is
     *              {@link SslClientConfig }
     */
    public void setSslClientConfig(SslClientConfig value) throws PropertyVetoException;

    /**
     * Gets the value of the iiopListener property.
     * <p/>
     * <p/>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the iiopListener property.
     * <p/>
     * <p/>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getIiopListener().add(newItem);
     * </pre>
     * <p/>
     * <p/>
     * <p/>
     * Objects of the following type(s) are allowed in the list
     * {@link IiopListener }
     */
    @Element
    public List<IiopListener> getIiopListener();



}

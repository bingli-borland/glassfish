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

import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Attribute;

import javax.validation.constraints.NotNull;
import java.beans.PropertyVetoException;

@Configured
public interface PrincipalMap extends ConfigBeanProxy {

    /**
     * Gets the value of the EISPrincipal - a Principal in the EIS
     * security domain that is being mapped to a Principal in the
     * application server's security domain.
     *
     * @return possible object is
     *         {@link String }
     */
    @Attribute(key=true)
    @NotNull
    public String getEisPrincipal();

    /**
     * Sets the value of the EISPrincipal - a Principal in the EIS
     * security domain that is being mapped to a Principal in the
     * application server's security domain.
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setEisPrincipal(String value) throws PropertyVetoException;

    /**
     * Gets the value of the Mapped Principal - A Principal that is
     * valid in the application server's security domain
     *
     * @return possible object is
     *         {@link String }
     */
    @Attribute
    @NotNull
    public String getMappedPrincipal();

    /**
     * Sets the value of the Mapped Principal - A Principal that is
     * valid in the application server's security domain
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setMappedPrincipal(String value) throws PropertyVetoException;

}

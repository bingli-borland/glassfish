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


package com.astra.enterprise.weld.connector;

import com.astra.enterprise.api.admin.config.ConfigExtension;
import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.Configured;

/**
 * @author <a href="mailto:j.j.snyder@oracle.com">JJ Snyder</a>
 */
@Configured
public interface CDIService extends ConfigExtension {
    /**
     * Gets the value of the enableImplicitCdi property.
     *
     * @return The value of the enableImplicitCdi property.
     */
    @Attribute (defaultValue="true", dataType=Boolean.class)
    String getEnableImplicitCdi();

    /**
     * Sets the value of the enableImplicitCdi property.
     *
     * @param value allowed object is {@link String }
     */
    void setEnableImplicitCdi(String value);

}

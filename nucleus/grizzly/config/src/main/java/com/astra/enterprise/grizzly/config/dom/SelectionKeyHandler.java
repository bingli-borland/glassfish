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


package com.astra.enterprise.grizzly.config.dom;

import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.types.PropertyBag;

/**
 * Defines Transport's SelectionKey handling logic.
 *
 * @deprecated This element is effectively ignored.  No equivalent replacement.
 */
@Configured
@Deprecated
public interface SelectionKeyHandler extends ConfigBeanProxy, PropertyBag {
    /**
     * SelectionKey handler name, which could be used as reference
     */
    @Attribute(key = true, required = true, dataType = String.class)
    String getName();

    void setName(String value);

    /**
     * SelectionKey handler implementation class
     */
    @Attribute(required = true, dataType = String.class)
    String getClassname();

    void setClassname(String value);
}

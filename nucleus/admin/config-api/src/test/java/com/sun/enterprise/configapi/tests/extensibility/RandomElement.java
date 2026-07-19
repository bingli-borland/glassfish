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


package com.sun.enterprise.configapi.tests.extensibility;

import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Attribute;
import com.astra.enterprise.api.admin.config.Named;

/**
 * @author Jerome Dochez
 */
@Configured
public interface RandomElement extends ConfigBeanProxy {

    @Attribute
    public String getAttr1();

    public void setAttr1(String string);
}

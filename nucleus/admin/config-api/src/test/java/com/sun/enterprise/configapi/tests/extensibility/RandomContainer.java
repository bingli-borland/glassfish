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

import com.astra.enterprise.api.admin.config.Container;
import com.astra.enterprise.api.admin.config.Named;
import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.Element;
import org.jvnet.hk2.config.Configured;

/**
 * @author Jerome Dochez
 */
@Configured
public interface RandomContainer extends Container, Named {

    @Attribute
    public String getNumberOfRuntime();

    public void setNumberOfRuntime();

    @Element
    public RandomElement getRandomElement();

    public void setRandomElement(RandomElement randomElement);
}

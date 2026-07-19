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


package com.sun.enterprise.config.serverbeans;

import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Configured;

import java.beans.PropertyVetoException;

/**
 * A domain.xml reference
 *
 * @author Jerome Dochez
 */
@Configured
public interface Ref extends ConfigBeanProxy {

    public String getRef();

    public void setRef(String refName) throws PropertyVetoException;
}

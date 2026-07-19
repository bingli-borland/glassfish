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


package com.astra.enterprise.config.support;

import org.glassfish.hk2.api.ActiveDescriptor;
import org.jvnet.hk2.annotations.Contract;
import org.jvnet.hk2.config.ConfigBean;

/**
 * Listens to config bean creation.
 *
 * @author Jerome Dochez
 */
@Contract
public interface ConfigBeanListener {

    /**
     * Notification that a new config beans has entered the configuration
     * tree.
     *
     * @param bean the new config bean
     */
    public void onEntered(ActiveDescriptor<ConfigBean> bean);

}

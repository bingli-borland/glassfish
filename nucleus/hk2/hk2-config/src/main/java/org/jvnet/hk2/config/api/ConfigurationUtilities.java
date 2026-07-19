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


package org.jvnet.hk2.config.api;

import java.util.List;

import org.jvnet.hk2.annotations.Contract;
import org.jvnet.hk2.config.AttributeChanges;
import org.jvnet.hk2.config.ConfigBean;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.TransactionCallBack;
import org.jvnet.hk2.config.TransactionFailure;
import org.jvnet.hk2.config.WriteableView;

/**
 * @author jwells
 *
 */
@Contract
public interface ConfigurationUtilities {
    /**
     * Adds this child bean to the parent with the given attributes.  Does not
     * start or end a configuration transaction
     * 
     * @param param
     * @param parent
     * @param childType
     * @param attributes
     * @param runnable
     * @return
     * @throws TransactionFailure
     */
    public Object addChildWithAttributes(ConfigBeanProxy param,
            ConfigBean parent,
            Class<? extends ConfigBeanProxy> childType,
            List<AttributeChanges> attributes,
            TransactionCallBack<WriteableView> runnable) throws TransactionFailure;

}

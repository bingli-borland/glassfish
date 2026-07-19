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


package com.sun.enterprise.deployment;

import java.util.Set;

import com.sun.enterprise.deployment.types.MessageDestinationReferencer;

public interface EjbMessageBeanDescriptor extends EjbDescriptor, MessageDestinationReferencer {

    String TYPE = "Message-driven";

    String getMessageListenerType();

    String getDestinationType();

    String getDurableSubscriptionName();

    String getResourceAdapterMid();

    String getMdbConnectionFactoryJndiName();

    public boolean hasQueueDest();

    void setResourceAdapterMid(String resourceAdapterMid);

    Set<EnvironmentProperty> getActivationConfigProperties();

    String getActivationConfigValue(String name);

    Set<EnvironmentProperty> getRuntimeActivationConfigProperties();

    void putRuntimeActivationConfigProperty(EnvironmentProperty prop);
}

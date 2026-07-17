/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.ejb.spi;

import com.sun.enterprise.deployment.EjbMessageBeanDescriptor;
import org.jvnet.hk2.annotations.Contract;

/*
 * A factory for creating MessageBeanClients.
 *
 * @author Kenneth Saks
 */
@Contract
public interface MessageBeanClientFactory {

    MessageBeanClient createMessageBeanClient(EjbMessageBeanDescriptor descriptor);

}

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


package org.jvnet.hk2.config;

import org.jvnet.hk2.annotations.Contract;

@Contract
public interface ConfigExtensionHandler<T extends ConfigBeanProxy> {

    public T handleExtension(Object owner, Class<T> extensionType, Object[] params);

}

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


package com.sun.enterprise.config.modularity.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

/**
 * To annotated the config beans that cannot have default configuration value build by the generic configuration creation mechanism.
 * For example, the com.astra.enterprise.loadbalancer.config.LoadBalancers cannot have default value because it will be an empty
 * collection and thus meaningless. This annotation preserve the current behaviour of the system and help developers
 * mark a config bean and prevent it being created using the default mechanisms.
 *
 * @author Masoud Kalali
 */

@Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface HasNoDefaultConfiguration {
}

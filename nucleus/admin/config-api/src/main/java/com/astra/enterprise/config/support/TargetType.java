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

import java.lang.annotation.*;

/**
 * Target type annotation defines valid target configuration elements for the annotated
 * command type. Valid configuration target are not expressed in terms of configuration
 * types but as semantic representation like Standalone Instance or Cluster.
 *
 * @author Jerome Dochez
 */
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Target(ElementType.TYPE)
public @interface TargetType {

    /**
     * Returns an ordered array of valid command target that will be used to validate
     * the command invocation target parameter.
     *
     * @return the list of valid command target by type
     */
    CommandTarget[] value() default {CommandTarget.DAS, CommandTarget.STANDALONE_INSTANCE, CommandTarget.CLUSTER,
                                        CommandTarget.CONFIG};    
}

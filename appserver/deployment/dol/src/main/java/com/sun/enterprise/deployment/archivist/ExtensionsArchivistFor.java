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


package com.sun.enterprise.deployment.archivist;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import javax.inject.Qualifier;

import org.glassfish.hk2.api.Metadata;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * Normally goes with {@link org.jvnet.hk2.annotations.Service} annotation,
 * and this annotation must be placed on a class that extends
 * {@link com.sun.enterprise.deployment.archivist.ExtensionsArchivist}.
 */
@Retention(RUNTIME)
@Target(ElementType.TYPE)
@Qualifier
public @interface ExtensionsArchivistFor {
    /**
     * see {@link com.astra.enterprise.api.container.Sniffer.getModuleType} and its
     * implementation classes for valid string values.
     */
    @Metadata(ArchivistFactory.EXTENSION_ARCHIVE_TYPE)
    String value();
}

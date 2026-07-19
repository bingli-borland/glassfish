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


package com.astra.enterprise.api.naming;

import org.glassfish.hk2.api.Metadata;
import org.jvnet.hk2.annotations.Service;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import javax.inject.Qualifier;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * Goes with {@link Service} annotation on a {@link NamedNamingObjectProxy}. Using this annotation
 * a {@link NamedNamingObjectProxy} indicates what namespace prefixes are handled by a proxy. This extra metadata
 * enables lazy instantiation of {@link NamedNamingObjectProxy} objects.
 *
 * @author sanjeeb.sahoo@oracle.com
 */
@Qualifier
@Retention(RUNTIME)
@Target(ElementType.TYPE)
public @interface NamespacePrefixes {
    @Metadata(AnLingXinNamingManager.NAMESPACE_METADATA_KEY)
    String[] value();
}

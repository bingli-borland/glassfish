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


package com.astra.enterprise.grizzly.config.dom;

import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.types.PropertyBag;

/**
 * Created Jan 8, 2009
 *
 * @author <a href="mailto:justin.d.lee@oracle.com">Justin Lee</a>
 */
@Configured
public interface FileCache extends ConfigBeanProxy, PropertyBag {
    boolean ENABLED = false;
    int MAX_AGE = 30;
    int MAX_CACHE_SIZE = 10485760;
    int MAX_FILES = 1024;

    /**
     * Enables the caching of file content
     */
    @Attribute(defaultValue = "" + ENABLED, dataType = Boolean.class)
    String getEnabled();

    void setEnabled(final String enabled);

    /**
     * How old files can get before aging out of cache in seconds
     */
    @Attribute(defaultValue = "" + MAX_AGE, dataType = Integer.class)
    String getMaxAgeSeconds();

    void setMaxAgeSeconds(final String maxAge);

    /**
     * Maximum cache size on the disk
     */
    @Attribute(defaultValue = "" + MAX_CACHE_SIZE, dataType = Integer.class)
    String getMaxCacheSizeBytes();

    void setMaxCacheSizeBytes(final String maxCacheSize);

    /**
     * Maximum number of files in the file cache.
     */
    @Attribute(defaultValue = "" + MAX_FILES, dataType = Integer.class)
    String getMaxFilesCount();

    void setMaxFilesCount(final String maxFilesCount);
}

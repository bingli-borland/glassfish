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

/**
 * Transfomer can transform a source object into a destination object, usually providing a different
 * view of the original object.
 *
 * @author Jerome Dochez
 */
public interface Transformer {

    /**
     * Returns a different view of the source object.
     *
     * @param source the source object to transform
     * @return the transformed view
     */
    public <T extends ConfigBeanProxy> T transform(T source);
}

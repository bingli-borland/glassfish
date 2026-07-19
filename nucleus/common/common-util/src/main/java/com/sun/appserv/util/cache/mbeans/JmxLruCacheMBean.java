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


/**
 * @Version $Id: JmxLruCacheMBean.java,v 1.4 2005/12/25 04:25:23 tcfujii Exp $
 * Created on May 4, 2005 1:15 PM
 */

package com.sun.appserv.util.cache.mbeans;

/**
 * This interface defines the attributes exposed by the LruCache MBean
 *
 * @author Krishnamohan Meduri (Krishna.Meduri@Sun.com)
 *
 */
public interface JmxLruCacheMBean extends JmxBaseCacheMBean {
    /**
     * Returns the current lenght of the LRU list
     */
    public Integer getLruListLength();

    /**
     * Returns the number of entries that have been trimmed
     */
    public Integer getTrimCount();
}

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
 * @Version $Id: JmxMultiLruCacheMBean.java,v 1.4 2005/12/25 04:25:23 tcfujii Exp $
 * Created on May 4, 2005 02:15 PM
 */

package com.sun.appserv.util.cache.mbeans;

/**
 * This interface defines the attributes exposed by the MultiLruCache MBean
 *
 * @author Krishnamohan Meduri (Krishna.Meduri@Sun.com)
 *
 */
public interface JmxMultiLruCacheMBean extends JmxBaseCacheMBean {

    /**
     * Returns the number of entries that have been trimmed
     */
    public Integer getTrimCount();

    /**
     * Returns the size of each segment
     */
    public Integer getSegmentSize();

    /**
     * Returns the legnth of the segment list
     */
    public Integer[] getSegmentListLength();
}

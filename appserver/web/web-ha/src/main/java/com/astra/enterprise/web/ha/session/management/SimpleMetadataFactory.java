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


package com.astra.enterprise.web.ha.session.management;

import org.glassfish.ha.store.util.SimpleMetadata;

/**
 * @author Mahesh Kannan
 * @author Rajiv Mordani
 * 
 */
public class
        SimpleMetadataFactory {

    //Full save
    public static SimpleMetadata createSimpleMetadata(long version, long lastAccessTime,
                                                      long maxInactiveInterval, byte[] state) {
        return new SimpleMetadata(version, lastAccessTime, maxInactiveInterval, state);
    }

    //Full save
    //updateTimeStamp
    public static SimpleMetadata createSimpleMetadata(long version, long lastAccessTime) {
        return new SimpleMetadata(version, lastAccessTime, 0, null);
    }


}

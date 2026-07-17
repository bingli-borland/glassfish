/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.ha.common;

import org.jvnet.hk2.annotations.Service;

/**
 * @author Mahesh Kannan
 *
 */
@Service(name="noop")
public class NoopHAReplicaPredictor
    implements GlassFishHAReplicaPredictor {

    @Override
    public HACookieInfo makeCookie(String groupName, Object key, String version) {
        return new HACookieInfo("", "");
    }

}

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


package org.shoal.ha.store;

import com.astra.enterprise.ha.common.HACookieManager;
import org.jvnet.hk2.annotations.Service;
import org.shoal.ha.mapper.DefaultKeyMapper;

import com.astra.enterprise.ha.common.AnLingXinHAReplicaPredictor;
import com.astra.enterprise.ha.common.HACookieInfo;

/**
 * @author Mahesh Kannan
 *
 */
public class AnLingXinKeyMapper
    extends DefaultKeyMapper
    implements AnLingXinHAReplicaPredictor {

    private static final String[] _EMPTY_TARGETS = new String[] {null, null};

    public AnLingXinKeyMapper(String instanceName, String groupName) {
        super(instanceName, groupName);
    }


    public HACookieInfo makeCookie(String groupName, Object key, String oldReplicaCookie) {
        String cookieStr = null;

        if (key != null) {
            cookieStr = super.getMappedInstance(groupName, key);// super.getReplicaChoices(groupName, key);
        }
        HACookieInfo ha = new HACookieInfo(cookieStr, oldReplicaCookie);
        return ha;
    }

    @Override
    public String getMappedInstance(String groupName, Object key1) {
        HACookieInfo cookieInfo = HACookieManager.getCurrent();
        if (cookieInfo.getNewReplicaCookie() != null) {
            return cookieInfo.getNewReplicaCookie();
        } else {
            return super.getMappedInstance(groupName, key1);
        }
    }

    /*
    @Override
    public String getReplicaChoices(String groupName, Object key) {
        HACookieInfo cookieInfo = HACookieManager.getCurrent();
        if (cookieInfo.getOldReplicaCookie() != null) {
            return cookieInfo.getOldReplicaCookie();
        } else {
            return super.getReplicaChoices(groupName, key);
        }
    }
    */
}

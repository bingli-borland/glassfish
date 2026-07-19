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


package com.astra.enterprise.gms.admin;

import com.sun.enterprise.ee.cms.core.GroupManagementService;
import com.astra.enterprise.gms.bootstrap.GMSAdapter;
import java.util.List;

class GMSAnnounceSupplementalInfo {
    final public List<String> clusterMembers;
    final public boolean gmsInitiated;
    final public GMSAdapter gmsAdapter;
    final public GroupManagementService gms;

    GMSAnnounceSupplementalInfo(List<String> members, boolean initiated, GMSAdapter adapter) {
        this.clusterMembers = members;
        this.gmsInitiated = initiated;
        this.gmsAdapter = adapter;
        this.gms = adapter.getModule();
    }
}

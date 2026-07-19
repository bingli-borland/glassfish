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


package com.astra.enterprise.ha.common;

/**
 * A Class to hold various info for the {KeyMapper}
 *  from HTTP cookies
 *
 * @author Mahesh Kannan
 *
 */
public class HACookieInfo {

    String newReplica;

    String oldReplica;

    public HACookieInfo(String newReplica, String oldReplica) {
        initialize(newReplica, oldReplica);
    }

    public HACookieInfo initialize(String newReplica, String oldReplica) {
        update(newReplica, oldReplica);

        return this;
    }

    public void update(String newReplica, String oldReplica) {
        if (newReplica != null && newReplica.trim().length() > 0) {
            this.newReplica = newReplica.trim();
        }

        if (oldReplica != null && oldReplica.trim().length() > 0) {
            this.oldReplica = oldReplica.trim();
        }
    }

    void reset() {
        newReplica = null;
        oldReplica = null;
    }

    public String getNewReplicaCookie() {
        return newReplica;
    }

    public String getOldReplicaCookie() {
        return oldReplica;
    }

    @Override
    public String toString() {
        return "HACookieInfo{" +
                "newReplica='" + newReplica + '\'' +
                ", oldReplica='" + oldReplica + '\'' +
                '}';
    }
}

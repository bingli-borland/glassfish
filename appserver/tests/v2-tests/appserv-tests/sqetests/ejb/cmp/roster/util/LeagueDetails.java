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


package com.sun.s1peqe.ejb.cmp.roster.util;

public class LeagueDetails implements java.io.Serializable {

    private String id;
    private String name;
    private String sport;

    public LeagueDetails (String id, String name, String sport) {
        this.id = id;
        this.name = name;
        this.sport = sport;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSport() {
        return sport;
    }

    public String toString() {
        String s = id + " " + name + " " + sport;
        return s;
    }
}

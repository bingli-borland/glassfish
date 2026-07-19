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


package com.sun.s1peqe.ejb.cmp.roster.ejb;

import java.util.*;
import javax.ejb.*;

public interface LocalLeague extends EJBLocalObject {
    public String getLeagueId();
    public String getName();
    public String getSport();
    public Collection getTeams();

    public void addTeam(LocalTeam team);
    public void dropTeam(LocalTeam team);
}

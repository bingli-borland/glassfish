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

public interface LocalTeam extends EJBLocalObject {
    public String getTeamId();
    public String getName();
    public String getCity();
    public Collection getPlayers();
    public LocalLeague getLeague();

    public ArrayList getCopyOfPlayers();
    public void addPlayer(LocalPlayer player);
    public void dropPlayer(LocalPlayer player);
}

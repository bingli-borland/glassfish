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


package team;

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
    public double getSalaryOfPlayer(String playerName);
    public String getTeamNameWithStringfunctionTests1(); 
    public String getTeamNameWithStringfunctionTests2(); 
    public String getTeamNameWithStringfunctionTests3(); 
    
}

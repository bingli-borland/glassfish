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

import java.util.Collection;
import javax.ejb.CreateException;
import javax.ejb.EJBLocalHome;
import javax.ejb.FinderException;

public interface LocalTeamHome extends EJBLocalHome {
    
    public LocalTeam create (String id, String name, String city)
        throws CreateException;
    
    public LocalTeam findByPrimaryKey (String id)
        throws FinderException;

    public Collection findAll() 
        throws FinderException;
    
    public Collection findByPlayerAndLeague(LocalPlayer player, 
                                            LocalLeague league)
                                            throws FinderException;
}

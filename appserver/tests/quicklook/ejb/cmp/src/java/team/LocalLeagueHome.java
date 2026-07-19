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

public interface LocalLeagueHome extends EJBLocalHome {
    
    public LocalLeague create (String id, String name, String sport)
        throws CreateException;
    
    public LocalLeague findByPrimaryKey (String id)
        throws FinderException;

    public Collection findAll() 
        throws FinderException;

    public LocalLeague findByName(String name)
        throws FinderException;					
        
}

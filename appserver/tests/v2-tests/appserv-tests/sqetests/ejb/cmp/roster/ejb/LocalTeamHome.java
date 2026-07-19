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

public interface LocalTeamHome extends EJBLocalHome {
    public LocalTeam create (String id, String name, String city)
        throws CreateException;
    
    public LocalTeam findByPrimaryKey (String id)
        throws FinderException;
}

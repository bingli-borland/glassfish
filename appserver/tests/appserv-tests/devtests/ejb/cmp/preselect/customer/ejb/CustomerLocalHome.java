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


package com.sun.s1peqe.ejb.cmp.preselect.ejb;

import java.util.*;
import javax.ejb.*;

public interface CustomerLocalHome extends EJBLocalHome {
    
    public CustomerLocal create (String id, String name) throws CreateException;
    
    public CustomerLocal findByPrimaryKey (String id)
        throws FinderException;
}

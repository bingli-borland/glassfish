/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package roster;

import java.io.Serializable;
import javax.ejb.CreateException;
import javax.ejb.EJBLocalHome;

public interface RosterHome extends EJBLocalHome {
 
    Roster create() throws CreateException;
}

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


package profile;

import javax.ejb.EJBHome;
/**
 *
 * @author  swchan2
 */
public interface ProfileInfoHome extends EJBHome{
    
    public ProfileInfoRemote create(String name) 
        throws java.rmi.RemoteException, javax.ejb.CreateException;
    
}

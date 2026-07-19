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


/*
 * NegativeRPAHome.java
 *
 */

package shopping;
import javax.ejb.EJBHome;
import shopping.NegativeRPARemote;
/**
 *
 * @author  Harpreet Singh
 * @version
 */
public interface NegativeRPAHome extends EJBHome{
    
    public NegativeRPARemote create(java.lang.String shopperName) 
        throws java.rmi.RemoteException, javax.ejb.CreateException;
    
}

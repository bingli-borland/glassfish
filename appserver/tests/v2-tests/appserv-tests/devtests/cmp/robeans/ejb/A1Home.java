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


package test;

import javax.ejb.*;
import java.rmi.*;

/**
 * @author mvatkina
 */

public interface A1Home extends javax.ejb.EJBHome {

    public A1 findByPrimaryKey(java.lang.String pk)  
            throws FinderException, RemoteException;
    
    public java.util.Collection findByShortName(java.lang.String shortName)  
            throws FinderException, RemoteException;
    
}

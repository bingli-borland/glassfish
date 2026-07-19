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


package create;

import javax.ejb.*;
import java.util.*;

/**
 * @author mvatkina
 */

public interface A1Home extends javax.ejb.EJBHome {
    
    public  A1 findByPrimaryKey(java.lang.String pk)  throws java.rmi.RemoteException, javax.ejb.FinderException;
    
    public  java.util.Collection findAll()  throws java.rmi.RemoteException, javax.ejb.FinderException;
    
    public  A1 create(java.lang.String name) throws java.rmi.RemoteException, javax.ejb.CreateException;
    
    public  A1 create(java.lang.String name, boolean b) throws java.rmi.RemoteException, javax.ejb.CreateException;
    
    public  A1 create(int i) throws java.rmi.RemoteException, javax.ejb.CreateException;
    
}

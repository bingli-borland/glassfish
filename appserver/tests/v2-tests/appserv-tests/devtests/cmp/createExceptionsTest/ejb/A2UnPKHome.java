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


package create;

import javax.ejb.*;
import java.util.*;

/**
 * @author mvatkina
 */

public interface A2UnPKHome extends javax.ejb.EJBHome {
    
    public  java.util.Collection findAll()  throws java.rmi.RemoteException, javax.ejb.FinderException;
    
    public  A2 create(java.lang.String name) throws java.rmi.RemoteException, javax.ejb.CreateException;
    
    public  A2 create(int i) throws java.rmi.RemoteException, javax.ejb.CreateException;
    
}

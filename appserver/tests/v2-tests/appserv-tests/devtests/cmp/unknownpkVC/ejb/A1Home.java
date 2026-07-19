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


package unknownpk;

import javax.ejb.*;
import java.util.*;

/**
 * @author mvatkina
 */

public interface A1Home extends javax.ejb.EJBHome {
    
    public  A1 findByPrimaryKey(Object pk)  throws java.rmi.RemoteException, javax.ejb.FinderException;
    
    public  A1 create(java.lang.String name) throws java.rmi.RemoteException, javax.ejb.CreateException;
    
}

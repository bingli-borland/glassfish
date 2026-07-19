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


package pkvalidation;

import javax.ejb.*;
import java.util.*;

/**
 * @author mvatkina
 */

public interface AHome extends javax.ejb.EJBHome {
    
    public  A findByPrimaryKey(APK pk)  throws java.rmi.RemoteException, javax.ejb.FinderException;
    
    public  A create(long i, java.lang.String name, double s) throws java.rmi.RemoteException, javax.ejb.CreateException;
    
}

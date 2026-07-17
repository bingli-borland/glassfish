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


package pkvalidation;

import javax.ejb.*;
import java.util.*;

/**
 * @author mvatkina
 */

public interface A extends javax.ejb.EJBObject {
 
    public String getLastname() throws java.rmi.RemoteException;
    
}


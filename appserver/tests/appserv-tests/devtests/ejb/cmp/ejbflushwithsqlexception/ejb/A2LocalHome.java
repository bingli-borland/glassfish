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


package com.sun.s1asdev.ejb.ejbflush;

import javax.ejb.*;
import java.util.*;

/**
 * @author mvatkina
 */

public interface A2LocalHome extends javax.ejb.EJBLocalHome {
    
    public  A2Local findByPrimaryKey(java.lang.String pk)  throws javax.ejb.FinderException;
    
    public  A2Local create(java.lang.String name) throws javax.ejb.CreateException;
    
}

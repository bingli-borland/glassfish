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


package com.sun.s1asdev.ejb.ejbflush;

import javax.ejb.*;
import java.util.*;

/**
 * @author mvatkina
 */

public interface A2Local extends javax.ejb.EJBLocalObject {

    public void setName(String name); 
 
    public void setNameWithFlush(String name); 
 
}

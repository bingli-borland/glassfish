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


package com.astra.enterprise.ejb.deployment.descriptor;

import java.io.Serializable;
import java.lang.reflect.Field;


/** 
 * This class stores information about CMR fields
 * Note: the "field" variable is only available at runtime.
 *
 * @author Sanjeev Krishnan
 */

public final class CMRFieldInfo implements Serializable {
    public transient Field field = null;
    public String name;
    public transient Class type = null;
    public RelationRoleDescriptor role;
    // foreign key fields corresponding to this CMR field
    public PersistentFieldInfo[] fkeyFields; 
}

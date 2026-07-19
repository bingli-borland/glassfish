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
 * SchemaUpdater.java
 *
 * Created on May 10, 2005, 4:23 PM
 */

package com.sun.enterprise.web;

import java.io.IOException;
import java.sql.SQLException;

/**
 *
 * @author  lwhite
 */
public interface SchemaUpdater {
    
    public void doSchemaCheck() throws IOException;
    
    public boolean doTablesExist() throws SQLException, ClassNotFoundException;   
    
}

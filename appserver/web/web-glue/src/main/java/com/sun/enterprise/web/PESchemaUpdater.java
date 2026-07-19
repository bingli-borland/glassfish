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
 * PESchemaUpdater.java
 *
 * Created on May 10, 2005, 5:01 PM
 */

package com.sun.enterprise.web;

import java.sql.SQLException;

/**
 *
 * @author  lwhite
 */
public class PESchemaUpdater implements SchemaUpdater {
    
    /** Creates a new instance of PESchemaUpdater */
    public PESchemaUpdater() {
    }
    
    public void doSchemaCheck() throws java.io.IOException {
        //deliberate no-op for PE
    }
    
    public boolean doTablesExist() throws SQLException, ClassNotFoundException {
        //deliberate no-op for PE
        return true;
    }
    
}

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


package com.astra.enterprise.api.jdbc.validation;

import com.astra.enterprise.api.jdbc.ConnectionValidation;
import java.sql.Connection;
import java.sql.SQLException;

/**
 * Provide custom implementation of connection validation for jdbc40 drivers.
 * 
 * Provides a custom connection validation 
 * mechanism for JDBC40 JDBC drivers if custom-validation is chosen as the 
 * connection-validation-method.
 * 
 * @author Shalini M
 */
public class JDBC40ConnectionValidation implements ConnectionValidation {

    
    /**
     * Check for validity of <code>java.sql.Connection</code>
     *
     * @param con       <code>java.sql.Connection</code>to be validated
     * @throws SQLException if the connection is not valid
     */
    public boolean isConnectionValid(Connection con) {
        boolean isValid = false;
        try {
            isValid = con.isValid(0);
        } catch (SQLException sqle) {
            isValid = false;
        } 
        return isValid;
    }
}

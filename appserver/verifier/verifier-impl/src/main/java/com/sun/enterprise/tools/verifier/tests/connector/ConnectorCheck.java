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
 * ConnectorCheck.java
 *
 * Created on September 19, 2000, 5:08 PM
 */

package com.sun.enterprise.tools.verifier.tests.connector;

import com.sun.enterprise.tools.verifier.Result;
import com.sun.enterprise.deployment.ConnectorDescriptor;

/**
 * All Connector architecture test implement this interface to be 
 * loaded and run inside the Verifier harness
 * 
 * @author  Jerome Dochez
 * @version 
 */
public interface ConnectorCheck {

    /**
     * <p>
     * all connector tests should implement this method. it run an individual
     * test against the resource adapter deployment descriptor. 
     * </p>
     *
     * @paramm descriptor deployment descriptor for the rar file
     * @return result object containing the result of the individual test
     * performed
     */    
    public Result check(ConnectorDescriptor descriptor);
}

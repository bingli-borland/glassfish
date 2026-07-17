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


package com.sun.enterprise.connectors.util;

import com.sun.enterprise.deployment.*;
import com.sun.appserv.connectors.internal.api.ConnectorRuntimeException;

/** Interface class of managed connection factory parser methods. 
 *  @author Srikanth P
 */
public interface MCFConfigParser extends ConnectorConfigParser {

    /**
     *  Obtains the connection definition names of a given rar.
     *  @param desc ConnectorDescriptor pertaining to rar.
     *  @return Array of connection definiton names as strings
     *  @throws ConnectorRuntimeException If rar is not exploded or 
     *                                    incorrect ra.xml 
     */
    public String[] getConnectionDefinitionNames(ConnectorDescriptor desc)
                      throws ConnectorRuntimeException;
}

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


package com.sun.enterprise.connectors.util;

import java.util.*;

import com.sun.appserv.connectors.internal.api.ConnectorConstants;
import com.sun.enterprise.connectors.*;
import com.sun.enterprise.deployment.*;
import com.sun.appserv.connectors.internal.api.ConnectorRuntimeException;

/**
 * Interface class of connector configuration parser methods.
 * Implemented by specific configuration parser classes.
 *
 * @author Srikanth P
 */
public interface ConnectorConfigParser {

    /**
     * Admin object type.
     */
    String AOR = ConnectorConstants.AO;

    /**
     * Managed connection factory type.
     */
    String MCF = ConnectorConstants.MCF;

    /**
     * Resource adapter type.
     */
    String RA = ConnectorConstants.RAR;

    /**
     * Message listener type.
     */
    String MSL = ConnectorConstants.MSL;

    /**
     * Instances of util classes. Used as composition pattern.
     */
    ConnectorDDTransformUtils ddTransformUtil = new ConnectorDDTransformUtils();
    ConnectorConfigParserUtils configParserUtil =
            new ConnectorConfigParserUtils();

    /**
     * Obtains the merged javabean properties (properties present in ra.xml
     * and introspected properties) of a specific configuration.
     *
     * @param desc              ConnectorDescriptor pertaining to rar .
     * @param connectionDefName Connection definition name or
     *                          admin object interface .
     * @return Merged properties.
     */
    Properties getJavaBeanProps(ConnectorDescriptor desc,
                                String connectionDefName, String rarName) throws ConnectorRuntimeException;

    /**
     * Gi
     * @param desc
     * @param rarName
     * @param keyFields
     * @return
     * @throws ConnectorRuntimeException
     */
    List<String> getConfidentialProperties(ConnectorDescriptor desc, String rarName,
                                           String... keyFields) throws ConnectorRuntimeException ;
}

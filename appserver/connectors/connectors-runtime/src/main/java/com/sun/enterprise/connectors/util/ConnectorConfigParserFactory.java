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

/**
 * This is a factory class for the connector configuration parser classes.
 *
 * @author Srikanth P
 */
public class ConnectorConfigParserFactory {


    /**
     * Returns a specific connector configuration parser class based on the
     * type of configurations to parse.
     *
     * @param type Parser class type.
     * @return parser class
     */
    public static ConnectorConfigParser getParser(String type) {

        if (type == null) {
            return null;
        }
        if (type.equals(ConnectorConfigParser.AOR)) {
            return new AdminObjectConfigParserImpl();
        } else if (type.equals(ConnectorConfigParser.MCF)) {
            return new MCFConfigParserImpl();
        } else if (type.equals(ConnectorConfigParser.RA)) {
            return new ResourceAdapterConfigParserImpl();
        } else if (type.equals(ConnectorConfigParser.MSL)) {
            return new MessageListenerConfigParserImpl();
        } else {
            return null;
        }
    }
}

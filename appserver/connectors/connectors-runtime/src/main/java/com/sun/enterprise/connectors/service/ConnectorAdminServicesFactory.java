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


package com.sun.enterprise.connectors.service;

import com.sun.appserv.connectors.internal.api.ConnectorConstants;

/**
 * This is a factory class for the connector admin services classes.
 *
 * @author Srikanth P
 */
public class ConnectorAdminServicesFactory {

    /**
     * Returns a specific connector admin service implemntation class based
     * on the type of service.
     *
     * @param type Service type.
     * @return COnnectorAdminService implementation class
     */
    public static ConnectorService getService(String type) {

        if (type == null) {
            return null;
        }

        if (type.equals(ConnectorConstants.CCP)) {
            return new ConnectorConnectionPoolAdminServiceImpl();
        } else if (type.equals(ConnectorConstants.CR)) {
            return new ConnectorResourceAdminServiceImpl();
        } else if (type.equals(ConnectorConstants.RA)) {
            return new ResourceAdapterAdminServiceImpl();
        } else if (type.equals(ConnectorConstants.SEC)) {
            return new ConnectorSecurityAdminServiceImpl();
        } else if (type.equals(ConnectorConstants.AOR)) {
            return new ConnectorAdminObjectAdminServiceImpl();
        } else {
            return null;
        }
    }
}

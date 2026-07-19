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


package com.sun.enterprise.connectors.authentication;

import java.io.Serializable;
import java.util.List;

/**
 * @author Kanwar Oberoi
 */
public class ConnectorSecurityMap implements Serializable {
    private String name;

    private List<String> principals;

    private List<String> userGroups;

    private EisBackendPrincipal backendPrincipal;

    public ConnectorSecurityMap(String name, List<String> principals,
                                List<String> userGroups, EisBackendPrincipal backendPrincipal) {
        this.name = name;
        this.principals = principals;
        this.userGroups = userGroups;
        this.backendPrincipal = backendPrincipal;
    }

    /**
     * @return Returns the backendPrincipal.
     */
    public EisBackendPrincipal getBackendPrincipal() {
        return this.backendPrincipal;
    }

    /**
     * @param backendPrincipal The backendPrincipal to set.
     */
    public void setBackendPrincipal(EisBackendPrincipal backendPrincipal) {
        this.backendPrincipal = backendPrincipal;
    }

    /**
     * @return Returns the name.
     */
    public String getName() {
        return this.name;
    }

    /**
     * @param name The name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return Returns the principals.
     */
    public List<String> getPrincipals() {
        return this.principals;
    }

    /**
     * @param principals The principals to set.
     */
    public void setPrincipals(List<String> principals) {
        this.principals = principals;
    }

    /**
     * @return Returns the userGroups.
     */
    public List<String> getUserGroups() {
        return this.userGroups;
    }

    /**
     * @param userGroups The userGroups to set.
     */
    public void setUserGroups(List<String> userGroups) {
        this.userGroups = userGroups;
    }
}

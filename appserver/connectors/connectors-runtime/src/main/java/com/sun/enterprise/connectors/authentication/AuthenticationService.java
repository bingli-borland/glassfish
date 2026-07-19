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

import java.security.Principal;
import java.util.Set;


/**
  * Interface class consisting of methods for securityMap functionality.
  * For a given principal/userGrooup, a mapping is done to a backendPrincipal
  * which is actually used to authenticate/get connection to the backend.
  * @author    Srikanth P
  */
public interface AuthenticationService {

    /** Maps the principal name to the backendPrincipal.
     *  @param principal Name of the principal
     *  @param principalSet principalSet
     *  @return mapped backendPrincipal.
     */
    public Principal mapPrincipal(Principal principal, Set principalSet);

}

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


package com.sun.enterprise.security.jacc.provider;

import java.security.Principal;
import java.util.BitSet;
import java.util.Set;
import javax.security.auth.Subject;

/**
 * 
 * @author monzillo
 */
public interface JACCRoleMapper {

    static final String HANDLER_KEY = "simple.jacc.provider.RoleMapper";
    static final String CLASS_NAME = "simple.jacc.provider.JACCRoleMapper.class";

    Set<String> getDeclaredRoles(String pcid);

    boolean isSubjectInRole(String pcid, Subject s, String roleName)
            throws SecurityException;

    boolean arePrincipalsInRole(String pcid, Principal[] principals,
            String roleName) throws SecurityException;

    Set<String> getRolesOfSubject(String pcid, Subject s)
            throws SecurityException, UnsupportedOperationException;

    Set<String> getRolesOfPrincipals(String pcid, Principal[] principals)
            throws SecurityException, UnsupportedOperationException;

    BitSet getRolesOfSubject(String pcid, String roles[], Subject s)
            throws SecurityException, UnsupportedOperationException;

    BitSet getRolesOfPrincipals(String pcid, String roles[], Principal[] principals)
            throws SecurityException, UnsupportedOperationException;

    Set<Principal> getPrincipalsInRole(String pcid, String roleName)
            throws SecurityException, UnsupportedOperationException;
}

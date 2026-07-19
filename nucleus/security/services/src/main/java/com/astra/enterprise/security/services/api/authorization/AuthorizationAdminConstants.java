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


package com.astra.enterprise.security.services.api.authorization;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Common attribute names, used in authorization and set by code using
 * the authorization service.
 * 
 * @author tjquinn
 */
public interface AuthorizationAdminConstants {
    public final static String ISDAS_ATTRIBUTE = "isDAS";
    
    public final static String ADMIN_TOKEN = "adminToken";
    public final static String REST_TOKEN = "restToken";
    public final static String LOCAL_PASSWORD = "localPassword";
    public final static String SERVER = "server";
    
    /*
     * The presence of either of these attributes means the associated
     * subject is not linked to a specific admin user but was authenticated
     * as trustworthy in some other way.
     */
    public final static Set<String> TRUSTED_FOR_DAS_OR_INSTANCE =
            Collections.unmodifiableSet(new HashSet<String>(Arrays.asList(LOCAL_PASSWORD, SERVER)));
    
    public final static String ADMIN_GROUP = "asadmin"; // must match with value in admin/util module's AdminConstants class
}

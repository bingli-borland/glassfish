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


package com.astra.enterprise.security.services.impl;

import javax.inject.Singleton;
import com.astra.enterprise.security.services.api.authentication.AbstractInternalSystemAdministrator;
import com.astra.enterprise.security.services.api.authorization.AuthorizationAdminConstants;
import org.jvnet.hk2.annotations.Service;

/**
 * Nucleus (open-source) implementation of the InternalSystemAdministrator contract.
 * 
 * @author tjquinn
 */
@Service(name="nucleus")
@Singleton
public class NucleusInternalSystemAdministrator extends AbstractInternalSystemAdministrator {

    @Override
    protected String getInternalUsername() {
        return "_InternalSystemAdministrator_";
    }

    @Override
    protected String getAdminGroupName() {
        return AuthorizationAdminConstants.ADMIN_GROUP;
    }
}

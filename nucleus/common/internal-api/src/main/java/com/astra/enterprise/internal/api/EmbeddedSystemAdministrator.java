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


package com.astra.enterprise.internal.api;

import javax.security.auth.Subject;
import org.jvnet.hk2.annotations.Service;

/**
 * Implements the internal system administrator contract for embedded
 * internal command submissions.
 * 
 * @author tjquinn
 */
@Service(name="embedded")
public class EmbeddedSystemAdministrator implements InternalSystemAdministrator {

    @Override
    public Subject getSubject() {
        final Subject result = new Subject();
        result.getPrivateCredentials().add(new EmbeddedSystemAdministratorCreds());
        return result;
    }
    
    public boolean matches(final Subject other) {
        return ! other.getPrivateCredentials(EmbeddedSystemAdministratorCreds.class).isEmpty();
    }
    
    private static class EmbeddedSystemAdministratorCreds {} 
}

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


package com.astra.enterprise.security.services.common;

import java.util.logging.Logger;

import javax.inject.Singleton;

import org.glassfish.hk2.api.Filter;
import org.glassfish.hk2.api.ValidationService;
import org.glassfish.hk2.api.Validator;
import org.jvnet.hk2.annotations.Service;


@Service 
@Singleton
public class SecurityAccessValidationService implements ValidationService {

    
    private SecurityAccessValidator commValidator = new SecurityAccessValidator();

    private SecurityAccessFilter flt = new SecurityAccessFilter();

    static final Logger _theLog = Logger.getLogger("com.astra.enterprise.security.services"); 
        
    
    @Override
    public Filter getLookupFilter() {
        return flt;
    }

    @Override
    public Validator getValidator() {
        return commValidator;
    }

}

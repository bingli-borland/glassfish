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


package com.sun.enterprise.admin.util;

import java.util.Map;
import javax.security.auth.Subject;
import com.astra.enterprise.api.admin.AdminCommand;
import com.astra.enterprise.api.admin.AuthorizationPreprocessor;
import org.glassfish.hk2.api.Rank;
import org.jvnet.hk2.annotations.Service;

/**
 *
 * @author tjquinn
 */
@Rank(Integer.MIN_VALUE)
@Service
public class NucleusAuthorizationPreprocessor implements AuthorizationPreprocessor {

    @Override
    public void describeAuthorization(Subject subject, String resourceName, String action, 
        AdminCommand command, Map<String, Object> context, Map<String, String> subjectAttributes, Map<String, String> resourceAttributes, Map<String, String> actionAttributes) {
    }

    
}

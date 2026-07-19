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


package com.astra.enterprise.loadbalancer.config.customvalidators;

import com.sun.enterprise.config.serverbeans.ClusterRef;
import com.astra.enterprise.loadbalancer.config.LbConfig;
import com.sun.enterprise.config.serverbeans.ServerRef;
import java.util.List;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import javax.validation.Payload;

/**
 * A simple constraint that validates lb-config children.
 * @author yamini
 */
public class RefValidator
    implements ConstraintValidator<RefConstraint, LbConfig>, Payload {

    @Override
    public void initialize(final RefConstraint constraint) {       
    }

    @Override
    public boolean isValid(final LbConfig bean,
        final ConstraintValidatorContext constraintValidatorContext) {
        if (bean == null) return true;
        
        List<ServerRef> sRefs = bean.getRefs(ServerRef.class);
        List<ClusterRef> cRefs = bean.getRefs(ClusterRef.class);
        
        if (sRefs.size() > 0 && cRefs.size() > 0) {
            return false;
        }
        return true;
    }
}


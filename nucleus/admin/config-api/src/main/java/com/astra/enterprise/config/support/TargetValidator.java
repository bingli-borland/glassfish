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


package com.astra.enterprise.config.support;

import org.glassfish.hk2.api.ServiceLocator;

/**
 * a extensible mechanism to define new configuration targets
 *
 * @author Jerome Dochez
 */
public interface TargetValidator {
    /**
     * returns true if the passed target parameter value is a valid identifier
     * of a target instance.
     *
     * @param habitat the habitat where to lookup all the target instances
     * @param target the target identifier to check
     * @return true if target is a valid identifier of a target instance
     */
    public boolean isValid(ServiceLocator habitat, String target);

    /**
     * Returns a internalized aware string describing the target type
     *
     * @return a type description
     */
    public String getDescription();
}

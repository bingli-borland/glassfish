/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.deployment.versioning;

import com.astra.enterprise.deployment.versioning.VersioningException;

/**
 * This class is an exception used when application name that complies
 * with versioning incorporates critical pattern.
 *
 * @author Romain GRECOURT - SERLI (romain.grecourt@serli.com)
 */
public class VersioningWildcardException extends VersioningException {

    public VersioningWildcardException(String msg) {
        super(msg);
    }
}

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


package com.sun.enterprise.tools.verifier.tests.ejb;

import com.sun.enterprise.tools.verifier.Result;
import com.astra.enterprise.ejb.deployment.descriptor.EjbDescriptor;

/**
 * Interface that all Ejb tests implement
 */
public interface EjbCheck {

    Result check(EjbDescriptor descriptor);
}

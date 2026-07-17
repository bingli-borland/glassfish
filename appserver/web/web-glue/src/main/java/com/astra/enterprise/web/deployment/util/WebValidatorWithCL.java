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


package com.astra.enterprise.web.deployment.util;

import com.sun.enterprise.deployment.InjectionCapable;

/**
 * This class validates the part of the web bundle descriptor that requires 
 * classloader
 *
 */
public class WebValidatorWithCL extends WebBundleValidator {
    /**
     * visits all entries within the component environment for which
     * isInjectable() == true.
     * @param the InjectionCapable environment dependency
     */
    protected void accept(InjectionCapable injectable) {
        acceptWithCL(injectable);
    }
}

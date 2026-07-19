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


package com.astra.enterprise.web.deployment.util;

import com.sun.enterprise.deployment.InjectionCapable;

/**
 * This class validates the part of the web bundle descriptor that 
 * does not require classloader
 *
 */
public class WebValidatorWithoutCL extends WebBundleValidator {
    
  /**
     * visits all entries within the component environment for which
     * isInjectable() == true.
     * @param the InjectionCapable environment dependency
     */
    public void accept(InjectionCapable injectable) {
        acceptWithoutCL(injectable);
    }
}

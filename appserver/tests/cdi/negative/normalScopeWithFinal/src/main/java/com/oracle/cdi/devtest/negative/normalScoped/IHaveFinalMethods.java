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


package com.oracle.cdi.devtest.negative.normalScoped;

/**
 * This class has final methods, and hence cannot
 * be proxied
 * 
 * @author jwells
 *
 */
public class IHaveFinalMethods {
    
    
    public final void iAmAFinalMethod() {
    }

}

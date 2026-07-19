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


package com.oracle.cdi.devtest.negative.normalScoped;

import javax.enterprise.context.ApplicationScoped;

/**
 * This class extends a class with final methods, but does not have any final
 * methods itself.  However, it still cannot be proxied because of the final.
 * 
 * This should cause a deployment failure
 * methods in the superclass
 * 
 * @author jwells
 *
 */
@ApplicationScoped
public class IExtendAClassWithFinalMethods extends IHaveFinalMethods {
}

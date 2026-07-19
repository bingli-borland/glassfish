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


package com.sun.enterprise.security;

import com.astra.enterprise.security.common.Group;
import com.astra.enterprise.security.common.PrincipalImpl;
import org.jvnet.hk2.annotations.Contract;

/**
 * Factory for Group and Principal instances.
 */
@Contract
public interface PrincipalGroupFactory {

    PrincipalImpl getPrincipalInstance(String name, String realm);

    Group getGroupInstance(String name, String realm);
}

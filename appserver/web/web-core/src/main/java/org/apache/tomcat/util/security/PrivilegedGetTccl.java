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


package org.apache.tomcat.util.security;

import java.security.PrivilegedAction;

public class PrivilegedGetTccl implements PrivilegedAction<ClassLoader> {
    @Override
    public ClassLoader run() {
        return Thread.currentThread().getContextClassLoader();
    }
}



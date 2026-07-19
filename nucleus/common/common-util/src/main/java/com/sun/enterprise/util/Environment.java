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


package com.sun.enterprise.util;

import java.util.logging.*;
import com.sun.logging.*;


/**
 * Environment class that contains information about
 * from where this appserver instance is being invoked from 
 */
public class Environment {

    private static String ENV_CLASS_NAME
         = "com.sun.enterprise.ee.util.OpenEnvironment";

    protected Environment() {
    }

    public static Environment obtain() {
        Environment e = new Environment();
        try {
            Object obj = java.security.AccessController.doPrivileged
                (new java.security.PrivilegedExceptionAction() {
                public java.lang.Object run() throws Exception {
                    return Class.forName(ENV_CLASS_NAME).newInstance();
                }
            });
            if (obj != null) {
                e = (Environment) obj;
            }
        } catch (Exception ex) {
        }
        return e;
    }

    public void activateEnvironment() {
        return;
    }
}

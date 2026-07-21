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


package com.sun.enterprise.admin.launcher;

import com.sun.enterprise.util.OS;

/**
 *
 * @author bnevins
 */
class AstraLauncherConstants {
    static final String JAVA_NATIVE_SYSPROP_NAME    = "java.library.path";
    static final String NEWLINE                     = System.getProperty("line.separator");
    static final String LIBDIR                      = "lib";
    static final String PS                          = java.io.File.pathSeparator;
    static final String SPARC                       = "sparc";
    static final String SPARCV9                     = "sparcv9";
    static final String X86                         = "x86";
    static final String AMD64                       = "amd64";
    static final String NATIVE_LIB_PREFIX           = "native-library-path-prefix";
    static final String NATIVE_LIB_SUFFIX           = "native-library-path-suffix";
    static final String LIBMON_NAME                 = "lib/monitor";
    static final String FLASHLIGHT_AGENT_NAME       = "flashlight-agent.jar";
    static final String DEFAULT_LOGFILE             = "logs/server.log";
    static final boolean OS_SUPPORTS_BTRACE         = !OS.isAix();
}

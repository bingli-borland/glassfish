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


package com.sun.enterprise.tools.verifier.util;

import java.util.Hashtable;
import java.util.logging.Logger;

/**
 * Class LogDomains
 */
public class LogDomains {

    
    private static final String DOMAIN_ROOT = "javax.enterprise.";

    public static final String AVK_VERIFIER_LOGGER =
        DOMAIN_ROOT + "system.tools.avk.tools.verifier";

    public static final String AVK_APPVERIFICATION_LOGGER =
        DOMAIN_ROOT + "system.tools.avk.appverification";

    public static final String AVK_APPVERIFICATION_TOOLS_LOGGER =
        DOMAIN_ROOT + "system.tools.avk.appverification.tools";

    public static final String AVK_APPVERIFICATION_XML_LOGGER =
        DOMAIN_ROOT + "system.tools.avk.appverification.xml";

    // RESOURCE_BUNDLES the name of the logging resource bundles.

    private static final String PACKAGE_ROOT = "com.sun.enterprise.";

    private static final String AVK_VERIFIER_BUNDLE =
        PACKAGE_ROOT + "tools.verifier.LocalStrings";

    // Note that these 3 bundles are packaged only in javke.jar and
    // they are not present in appserv-rt.jar
    private static final String AVK_APPVERIFICATION_BUNDLE =
        PACKAGE_ROOT + "appverification.LocalStrings";

    private static final String AVK_APPVERIFICATION_TOOLS_BUNDLE =
        PACKAGE_ROOT + "appverification.tools.LocalStrings";

    private static final String AVK_APPVERIFICATION_XML_BUNDLE =
        PACKAGE_ROOT + "appverification.xml.LocalStrings";

    // static field
    private static Hashtable<String, Logger> loggers = null;

    // static initializer
    static {
      loggers = new Hashtable<String, Logger>();
      loggers.put(AVK_VERIFIER_LOGGER,
                  Logger.getLogger(AVK_VERIFIER_LOGGER,
                                   AVK_VERIFIER_BUNDLE));
      // When run in instrumentation mode, with javke.jar in classpath
      // the calls below will succeed
      try {
      loggers.put(AVK_APPVERIFICATION_LOGGER,
                  Logger.getLogger(AVK_APPVERIFICATION_LOGGER,
                                   AVK_APPVERIFICATION_BUNDLE));
      loggers.put(AVK_APPVERIFICATION_TOOLS_LOGGER,
                  Logger.getLogger(AVK_APPVERIFICATION_TOOLS_LOGGER,
                                   AVK_APPVERIFICATION_TOOLS_BUNDLE));
      loggers.put(AVK_APPVERIFICATION_XML_LOGGER,
                  Logger.getLogger(AVK_APPVERIFICATION_XML_LOGGER,
                                   AVK_APPVERIFICATION_XML_BUNDLE));
      }catch(Exception e) {
         // during normal appserver-run, these 3 initializations will fail
      }
    }

    private LogDomains() {} // prevent instance creation

    public static Logger getLogger(String name) {
        return loggers.get(name);
    }

    public static Logger getDefaultLogger() {
        return loggers.get(AVK_VERIFIER_LOGGER);
    }
}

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


package com.sun.enterprise.deployment.xml;

/** 
 * This interface holds all the XML tag names for a J2EE application
 * deployment descriptor.
 * @author Danny Coward
 */

public interface ApplicationTagNames extends TagNames {
     public static String APPLICATION = "application";
     public static String APPLICATION_NAME = "application-name";
     public static String INITIALIZE_IN_ORDER = "initialize-in-order";
     public static String MODULE = "module";
     public static String EJB = "ejb";
     public static String WEB = "web";
     public static String APPLICATION_CLIENT = "java";
     public static String CONNECTOR = "connector";
     public static String ALTERNATIVE_DD = "alt-dd";
     public static String SECUTIRY_ROLE = "security-role";
     public static String ROLE_NAME = "role-name";
     public static String CONTEXT_ROOT = "context-root";
     public static String WEB_URI = "web-uri";
     public static String LIBRARY_DIRECTORY = "library-directory";

}


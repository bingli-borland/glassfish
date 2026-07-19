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


package com.sun.enterprise.server.logging.diagnostics;

/**
 * Constants for all Diagnostics Related stuff.
 *
 * @author Hemanth Puttaswamy
 * @AUTHOR Carla Mott
 */
public class DiagConstants{
     public static final int MAX_CAUSES_AND_CHECKS = 5;
  
     // The causes in the Resource Bundle will be in the format
     // <messageId>.diag.cause.<cause number>
     public static final String CAUSE_PREFIX = ".diag.cause.";

     // The causes in the Resource Bundle will be in the format
     // <messageId>.diag.check.<check number>
     public static final String CHECK_PREFIX = ".diag.check.";

     public static final String URI_PREFIX = 
         "http://docs.sun.com/diagnostics/jes/appserver/";

     public static final String JDO_MESSAGE_PREFIX = "JDO"; 
}
     

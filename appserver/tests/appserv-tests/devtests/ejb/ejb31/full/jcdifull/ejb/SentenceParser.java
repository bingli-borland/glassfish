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


package org.jboss.weld.examples.translator;

import java.util.Arrays;
import java.util.List;

public class SentenceParser  
{ 
   
   public List<String> parse(String text) 
   {
      return Arrays.asList( text.split("[.?]") );
   }
   
} 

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

import javax.ejb.Local;

@Local 
public interface Translator 
{ 

   public String translate(String sentence);
   
}

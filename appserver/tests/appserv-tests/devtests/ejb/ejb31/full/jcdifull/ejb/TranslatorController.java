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

public interface TranslatorController
{
   
   public String getText();
   
   public void setText(String text);
   
   public void translate();
   
   public String getTranslatedText();
   
   public void remove();
   
}

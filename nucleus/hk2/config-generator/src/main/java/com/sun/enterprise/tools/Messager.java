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


package com.sun.enterprise.tools;

/**
 * Abstraction for a Messager
 * 
 * @author Jeff Trent
 */
public interface Messager {

  void printError(String msg, Exception e);
  
}

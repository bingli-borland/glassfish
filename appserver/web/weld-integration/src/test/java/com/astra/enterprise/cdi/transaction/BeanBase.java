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


package com.astra.enterprise.cdi.transaction;


/**
 *
 */
public class BeanBase {
  public String foo() {
    return "In " + this + ".foo()";
  }
  public String foo(String s) {
    return "In " + this + ".foo() s:"+s;
  }
}

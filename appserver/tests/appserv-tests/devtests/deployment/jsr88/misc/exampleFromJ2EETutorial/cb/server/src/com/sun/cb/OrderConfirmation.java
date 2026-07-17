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


package com.sun.cb;
 
public class OrderConfirmation {

  private OrderBean ob;
  private ConfirmationBean cb;

  public OrderConfirmation(OrderBean ob, ConfirmationBean cb) {
     this.ob = ob;
     this.cb = cb;
  }
  
  public OrderBean getOrderBean() {
    return ob;
  }
  
  public ConfirmationBean getConfirmationBean() {
    return cb;
  } 
}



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


package com.sun.cb;

import java.util.*;
 
public class OrderConfirmations {
  ArrayList items = null;

  public OrderConfirmations() {
  	items = new ArrayList();
  }

  public synchronized void add(OrderConfirmation oc) {
    items.add(oc);
  }
  
  
  public synchronized Collection getItems() {
      return items;
  }

  protected void finalize() throws Throwable {
      items.clear();
  }

  public synchronized void clear() {
      items.clear();
  }
}


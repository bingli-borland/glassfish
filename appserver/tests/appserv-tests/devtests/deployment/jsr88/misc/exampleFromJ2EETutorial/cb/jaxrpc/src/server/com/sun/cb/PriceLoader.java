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
import java.math.BigDecimal;
import java.lang.reflect.Array;

public final class PriceLoader {

    public static final PriceItemBean[] loadItems(String propsName) {

       ResourceBundle priceBundle = 
           ResourceBundle.getBundle(propsName);
  
       Enumeration bundleKeys = priceBundle.getKeys();
       ArrayList keyList = new ArrayList();

       while (bundleKeys.hasMoreElements()) {
           String key = (String)bundleKeys.nextElement();
           String value  = priceBundle.getString(key);
           keyList.add(value);
       } 

       PriceItemBean[] items = 
           (PriceItemBean[])Array.newInstance(PriceItemBean.class, keyList.size());
       int k = 0;
       for (Iterator it=keyList.iterator(); it.hasNext(); ) {
           String s = (String)it.next();
           int commaIndex = s.indexOf(","); 
           String name = s.substring(0, commaIndex).trim();
           String price = s.substring(commaIndex + 1, s.length()).trim();
           items[k] = new PriceItemBean(name, new BigDecimal(price));
           k++;
       }

       return items;
   } 
} 

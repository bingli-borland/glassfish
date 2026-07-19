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

import java.math.BigDecimal;
import java.util.*;

public class SupplierImpl implements SupplierIF {

    public ConfirmationBean placeOrder(OrderBean order) {

         Date tomorrow = com.sun.cb.DateHelper.addDays(new Date(), 1);
         ConfirmationBean confirmation =
             new ConfirmationBean(order.getId(), 
                 DateHelper.dateToCalendar(tomorrow));
         return confirmation;
    }

    public PriceListBean getPriceList() {

       PriceListBean priceList = loadPrices();
       return priceList;
    }

    private PriceListBean loadPrices() {

       String propsName = "com.sun.cb.SupplierPrices";
       Date today = new Date();
       Date endDate = DateHelper.addDays(today, 30);

       PriceItemBean[] priceItems = PriceLoader.loadItems(propsName);
       PriceListBean priceList = 
           new PriceListBean(DateHelper.dateToCalendar(today),
               DateHelper.dateToCalendar(endDate), priceItems);

       return priceList;
    }

} // class


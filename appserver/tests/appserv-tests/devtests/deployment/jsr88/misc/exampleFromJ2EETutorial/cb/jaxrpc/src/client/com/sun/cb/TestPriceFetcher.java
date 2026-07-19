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

public class TestPriceFetcher {

    public static void main(String[] args) {
        try {

            PriceListBean priceList = PriceFetcher.getPriceList(args[0]);
            System.out.println(args[0]);
            System.out.println(
                DateHelper.format(priceList.getStartDate(), "MM/dd/yy")
                + " " +
                DateHelper.format(priceList.getEndDate(), "MM/dd/yy"));

            PriceItemBean[] items = priceList.getPriceItems();
            for (int i = 0; i < items.length; i++) {
            System.out.println(
                items[i].getCoffeeName() + " " + items[i].getPricePerPound());
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }    
}

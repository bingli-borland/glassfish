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

public class ShoppingCartItem {
    RetailPriceItem item;
    BigDecimal pounds;
    BigDecimal price;


    public ShoppingCartItem() {}

    public ShoppingCartItem(RetailPriceItem item, BigDecimal pounds, BigDecimal price) {
        this.item = item;
        this.pounds = pounds;
        this.price = price;
    }

    public void setItem(RetailPriceItem item) {
        this.item = item;
    }

    public void setPounds(BigDecimal pounds) {
        this.pounds=pounds;
    }

    public void setPrice(BigDecimal price) {
        this.price=price;
    }

    public RetailPriceItem getItem() {
        return item;
    }


    public BigDecimal getPounds() {
        return pounds;
    }		 

    public BigDecimal getPrice() {
        return price;
    }
}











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

import java.io.Serializable;
import java.math.BigDecimal;

public class LineItemBean implements Serializable {

    private String coffeeName;
    private BigDecimal pounds;
    private BigDecimal price;

    public LineItemBean() { }

    public LineItemBean(String coffeeName, BigDecimal pounds,
        BigDecimal price) {

        this.coffeeName = coffeeName;
        this.pounds = pounds;
        this.price = price;
    }

    public String getCoffeeName() {
        return coffeeName;
    }

    public void setCoffeeName(String coffeeName) {
        this.coffeeName = coffeeName;
    }

    public BigDecimal getPounds() {
        return pounds;
    }

    public void setPounds(BigDecimal pounds) {
        this.pounds = pounds;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

}

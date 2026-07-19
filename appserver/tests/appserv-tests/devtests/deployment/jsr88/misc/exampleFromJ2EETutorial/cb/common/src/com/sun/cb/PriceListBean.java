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

import java.io.Serializable;
import java.util.*;

public class PriceListBean implements Serializable {

    private Calendar startDate;
    private Calendar endDate;
    private PriceItemBean[] priceItems;

    public PriceListBean() {
    }

    public PriceListBean(Calendar startDate, Calendar endDate,
        PriceItemBean[] priceItems) {

        this.startDate = startDate;
        this.endDate = endDate;
        this.priceItems = priceItems;
    }

    public Calendar getStartDate() {
        return startDate;
    }

    public void setStartDate(Calendar date) {
        this.startDate = date;
    }

    public Calendar getEndDate() {
        return endDate;
    }

    public void setEndDate(Calendar date) {
        this.endDate = date;
    }

    public PriceItemBean[] getPriceItems() {
        return priceItems;
    }

    public void setPriceItems(PriceItemBean[] priceItems) {
        this.priceItems = priceItems;
    }

}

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

public class ConfirmationBean implements Serializable {

    private String orderId;
    private Calendar shippingDate;

    public ConfirmationBean() { }

    public ConfirmationBean(String orderId, Calendar shippingDate) {

        this.orderId = orderId;
        this.shippingDate = shippingDate;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public Calendar getShippingDate() {
        return shippingDate;
    }

    public void setShippingDate(Calendar shippingDate) {
        this.shippingDate = shippingDate;
    }
}

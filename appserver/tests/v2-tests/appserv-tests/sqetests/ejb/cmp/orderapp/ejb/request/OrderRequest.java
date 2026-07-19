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


package request;

import java.io.Serializable;


public class OrderRequest implements Serializable {

    public Integer orderId;
    public char status;
    public int discount;
    public String shipmentInfo;

    public OrderRequest(Integer orderId, char status,
            int discount, String shipmentInfo) {

        this.orderId = orderId;
        this.status = status;
        this.discount = discount;
        this.shipmentInfo = shipmentInfo;
    }
}

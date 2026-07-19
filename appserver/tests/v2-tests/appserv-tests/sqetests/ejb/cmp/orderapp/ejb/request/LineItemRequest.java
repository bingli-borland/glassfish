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


public class LineItemRequest implements Serializable {

    public Integer orderId;
    public String partNumber;
    public int revision;
    public int quantity;

    public LineItemRequest(Integer orderId, String partNumber,
            int revision, int quantity) {

        this.orderId = orderId;
        this.partNumber = partNumber;
        this.revision = revision;
        this.quantity = quantity;
    }
}

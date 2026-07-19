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

public class VendorPartRequest implements Serializable {

    public String partNumber;
    public int revision;
    public String description;
    public double price;
    public int vendorId;

    public VendorPartRequest(String partNumber, int revision,
            String description, double price, int vendorId) {

        this.partNumber = partNumber;
        this.revision = revision;
        this.description = description;
        this.price = price;
        this.vendorId = vendorId;
    }
}

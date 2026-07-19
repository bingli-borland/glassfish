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

public class VendorRequest implements Serializable {

    public int vendorId;
    public String name;
    public String address;
    public String contact;
    public String phone;

    public VendorRequest(int vendorId, String name, String address,
            String contact, String phone) {

        this.vendorId = vendorId;
        this.name = name;
        this.address = address;
        this.contact = contact;
        this.phone = phone;
    }
}

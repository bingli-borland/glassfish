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


package dataregistry;

import javax.ejb.*;


public interface LocalVendorPartHome extends EJBLocalHome {
 
    public LocalVendorPart findByPrimaryKey(Object aKey)
            throws FinderException;

    public LocalVendorPart create(String description, double price,
            LocalPart part) throws CreateException;

    public Double getAvgPrice();

    public Double getTotalPricePerVendor(int vendorId);

}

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

import java.util.Collection;

import javax.ejb.*;


public interface LocalVendorHome extends EJBLocalHome {

    public LocalVendor findByPrimaryKey(VendorKey aKey) throws FinderException;

    public LocalVendor create(int vendorId, String name, String address,
            String contact, String phone) throws CreateException;

    public Collection findByPartialName(String name) throws FinderException;

    public Collection findByOrder(Integer orderId) throws FinderException;

}

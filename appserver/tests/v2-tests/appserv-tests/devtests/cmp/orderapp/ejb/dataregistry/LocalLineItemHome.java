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


package dataregistry;

import java.util.Collection;

import javax.ejb.*;


public interface LocalLineItemHome extends EJBLocalHome {

    public LocalLineItem findByPrimaryKey(LineItemKey aKey)
            throws FinderException;

    public LocalLineItem create(LocalOrder order, int quantity,
            LocalVendorPart vendorPart) throws CreateException;

    public Collection findAll() throws FinderException;
}

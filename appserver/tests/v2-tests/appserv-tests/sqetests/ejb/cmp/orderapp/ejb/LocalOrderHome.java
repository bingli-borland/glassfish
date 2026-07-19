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


public interface LocalOrderHome extends EJBLocalHome {

    public LocalOrder findByPrimaryKey(Integer aKey)
            throws FinderException;

    public LocalOrder create(Integer orderId, char status, int discount,
            String shipmentInfo) throws CreateException;

    public void adjustDiscount(int adjustment);
}

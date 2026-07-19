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


public interface LocalLineItem extends EJBLocalObject {

    public int getQuantity();

    public LocalVendorPart getVendorPart();

}


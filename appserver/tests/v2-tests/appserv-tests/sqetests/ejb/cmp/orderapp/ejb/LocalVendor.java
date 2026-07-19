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


public interface LocalVendor extends EJBLocalObject {

        public void addVendorPart(LocalVendorPart part);

        public int getVendorId();

        public String getName();

        public String getContact();
}


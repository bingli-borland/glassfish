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


public interface LocalPart extends EJBLocalObject {

    public void setBomPart(LocalPart bomPart);

    public LocalVendorPart getVendorPart();

    public Collection getParts();

}


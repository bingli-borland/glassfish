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

import java.io.Serializable;
import java.util.Date;

import javax.ejb.*;


public interface LocalPartHome extends EJBLocalHome {

    public LocalPart findByPrimaryKey(PartKey aKey)
            throws FinderException;

    public LocalPart create(String partNumber, int revision, String description,
            Date revisionDate, String specification, Serializable drawing)
            throws CreateException;

}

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


/*
 * DateType.java
 *
 * Created on April 14, 2000
 */

package com.sun.jdo.spi.persistence.support.sqlstore.query.util.type;

/** 
 * Instances of this type represent the types java.util.Date,
 * java.sql.Date, java.sql.Time or java.sql.Timestamp.
 * 
 * @author  Michael Bouschen
 */
public class DateType
    extends ClassType
{
    /**
     *
     */
    public DateType(String name, Class clazz, int enumType, TypeTable typetab)
    {
        super(name, clazz, enumType, typetab);
    }
}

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
 * StringType.java
 *
 * Created on April 19, 2000
 */

package com.sun.jdo.spi.persistence.support.sqlstore.query.util.type;

import com.sun.jdo.spi.persistence.utility.FieldTypeEnumeration;

/**
 *
 * @author  Michael Bouschen
 * @version 0.1
 */
public class StringType
    extends ClassType
{
    /**
     *
     */
    public StringType(TypeTable typetab)
    {
        super("java.lang.String", String.class, FieldTypeEnumeration.STRING, typetab); //NOI18N
    }

    /**
     * String defines an ordering.
     */
	public boolean isOrderable()
	{
		return true;
	}
}



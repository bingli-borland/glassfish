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
 * BooleanType.java
 *
 * Created on April 5, 2000
 */

package com.sun.jdo.spi.persistence.support.sqlstore.query.util.type;

import com.sun.jdo.spi.persistence.utility.FieldTypeEnumeration;

/**
 * This class represents the type boolean
 *
 * @author  Michael Bouschen
 * @version 0.1
 */
public class BooleanType
    extends PrimitiveType
{
    /**
     *
     */
    public BooleanType()
    {
        super("boolean", boolean.class, FieldTypeEnumeration.BOOLEAN_PRIMITIVE); //NOI18N
    }
}

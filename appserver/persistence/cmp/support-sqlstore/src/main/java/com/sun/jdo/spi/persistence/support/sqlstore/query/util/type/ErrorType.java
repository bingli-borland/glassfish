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
 * ErrorType.java
 *
 * Created on March 8, 2000
 */

package com.sun.jdo.spi.persistence.support.sqlstore.query.util.type;

/**
 * This class represents the internal error type used during semantic analysis.
 *
 * @author  Michael Bouschen
 * @version 0.1
 */
public class ErrorType
    extends Type
{
    /**
     *
     */
    ErrorType()
    {
        super("jdoErrorType", void.class); //NOI18N
    }

    /**
     *
     */
    public boolean isCompatibleWith(Type type)
    {
        return true;
    }

    /**
     *
     */
        public boolean isOrderable()
        {
                return true;
        }
}

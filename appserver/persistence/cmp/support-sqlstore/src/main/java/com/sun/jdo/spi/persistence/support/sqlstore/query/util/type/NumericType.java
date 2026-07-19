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
 * NumericType.java
 *
 * Created on March 8, 2000
 */

package com.sun.jdo.spi.persistence.support.sqlstore.query.util.type;

/** 
 * This class is the super class for all integral and floating point types.
 *
 * @author  Michael Bouschen
 * @version 0.1
 */
public abstract class NumericType
    extends PrimitiveType
    implements NumberType
{
    /**
     *
     */
    public NumericType(String name, Class clazz, int enumType)
    {
        super(name, clazz, enumType);
    }
    
    /**
     * A numeric type defines an ordering.
     */
    public boolean isOrderable()
    {
        return true;
    }

    /**
     * Converts the specified value into a value of this numeric type.
     * E.g. an Integer is converted into a Double, if this represents 
     * the numeric type double.
     * @param value value to be converted
     * @return converted value
     */
    public abstract Number getValue(Number value);

    /**
     * Returns -value. 
     * @param value value to be negated
     * @return -value
     */
    public abstract Number negate(Number value);
   
}

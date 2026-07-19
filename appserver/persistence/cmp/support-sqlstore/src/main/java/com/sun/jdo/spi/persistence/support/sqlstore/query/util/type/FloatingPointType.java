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
 * FloatingPointType.java
 *
 * Created on April 5, 2000
 */

package com.sun.jdo.spi.persistence.support.sqlstore.query.util.type;

/** 
 * This class represents the types float and double.
 *
 * @author  Michael Bouschen
 * @version 0.1
 */
public class FloatingPointType
    extends NumericType
{
    /**
     *
     */
    public FloatingPointType(String name, Class clazz, int enumType)
    {
        super(name, clazz, enumType);
    }

    /**
     * Converts the specified value into a value of this numeric type.
     * E.g. an Integer is converted into a Double, if this represents 
     * the numeric type double.
     * @param value value to be converted
     * @return converted value
     */
    public Number getValue(Number value)
    {
        Number ret = null;

        if (value == null)
            ret = null;
        else if ("double".equals(getName()))
            ret = new Double(value.doubleValue());
        else if ("float".equals(getName()))
            ret = new Float(value.floatValue());

        return ret;
    }

    /**
     * Returns -value. 
     * @param value value to be negated
     * @return -value
     */
    public Number negate(Number value)
    {
        Number ret = null;

        if (value == null)
            ret = null;
        else if ("double".equals(getName()))
            ret = new Double(-value.doubleValue());
        else if ("float".equals(getName()))
            ret = new Float(-value.floatValue());

        return ret;
    }
}

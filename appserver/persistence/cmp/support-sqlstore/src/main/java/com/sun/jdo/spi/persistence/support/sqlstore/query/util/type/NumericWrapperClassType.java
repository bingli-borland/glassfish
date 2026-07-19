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
 * NumericWrapperClassType.java
 *
 * Created on April 14, 2000
 */

package com.sun.jdo.spi.persistence.support.sqlstore.query.util.type;

/** 
 *
 * @author  Michael Bouschen
 * @version 0.1
 */
public class NumericWrapperClassType
    extends WrapperClassType
    implements NumberType
{
    /**
     *
     */
    public NumericWrapperClassType(String name, Class clazz, int enumType, 
                                   PrimitiveType primitiveType, TypeTable typetab)
    {
        super(name, clazz, enumType, primitiveType, typetab);
    }
    
    /**
     * A numeric wrapper class type defines an ordering.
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
    public Number getValue(Number value)
    {
        return ((NumericType)primitiveType).getValue(value);
    }

    /**
     * Returns -value. 
     * @param value value to be negated
     * @return -value
     */
    public Number negate(Number value)
    {
        return ((NumericType)primitiveType).negate(value);
    }
}

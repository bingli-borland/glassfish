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
 * PrimitiveType.java
 *
 * Created on March 8, 2000
 */

package com.sun.jdo.spi.persistence.support.sqlstore.query.util.type;

/**
 * Super class for boolean type, char type,
 * and all numeric types.
 *
 * @author  Michael Bouschen
 * @version 0.1
 */
public class PrimitiveType
  extends Type
{
    /**
     *
     */
    protected WrapperClassType wrapper;

    /**
     *
     */
    public PrimitiveType(String name, Class clazz, int enumType)
    {
        super(name, clazz, enumType);
    }

    /**
     *
     */
    public boolean isCompatibleWith(Type type)
    {
        if (type instanceof PrimitiveType)
            return ((PrimitiveType)type).clazz.isAssignableFrom(clazz);
        else
            return false;
    }

    /**
     *
     */
    public WrapperClassType getWrapper()
    {
        return wrapper;
    }

    /**
     *
     */
    public void setWrapper(WrapperClassType wrapper)
    {
        this.wrapper = wrapper;
    }


}

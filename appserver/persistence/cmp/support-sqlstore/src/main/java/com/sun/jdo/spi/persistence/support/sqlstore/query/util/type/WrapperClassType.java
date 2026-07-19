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
 * WrapperClassType.java
 *
 * Created on April 14, 2000
 */

package com.sun.jdo.spi.persistence.support.sqlstore.query.util.type;

/** 
 *
 * @author  Michael Bouschen
 * @version 0.1
 */
public class WrapperClassType
    extends ClassType
{

    /**
     *
     */
    protected PrimitiveType primitiveType;

    /**
     *
     */
    public WrapperClassType(String name, Class clazz, int enumType, 
                            PrimitiveType primitiveType, TypeTable typetab)
    {
        super(name, clazz, enumType, typetab);
        this.primitiveType = primitiveType;
    }
    
    /**
     *
     */
    public PrimitiveType getPrimitiveType()
    {
        return primitiveType;
    }
    
}

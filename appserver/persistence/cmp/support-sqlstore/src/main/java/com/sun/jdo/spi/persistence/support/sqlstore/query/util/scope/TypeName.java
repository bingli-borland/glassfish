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
 * TypeName.java
 *
 * Created on March 8, 2000
 */

package com.sun.jdo.spi.persistence.support.sqlstore.query.util.scope;

import com.astra.enterprise.persistence.common.I18NHelper;

import com.sun.jdo.spi.persistence.support.sqlstore.query.util.type.Type;

/**
 * An object of class TypeName is used if an identifier
 * is declared as class name (using an import statement).
 *
 * @author  Michael Bouschen
 * @version 0.1
 */
public class TypeName
  extends Definition
{
    /**
     * The full qualified name of the class.
     */
    protected String qualifiedName;

    /**
     *
     */
    public TypeName(Type type, String qualifiedName)
    {
        super(type);
        this.qualifiedName = qualifiedName;
    }
	
    /**
     *
     */
	public String getName()
	{
		return I18NHelper.getMessage(messages, "scope.classname.getname.name"); //NOI18N
	}

    /**
     *
     */
    public String getQualifiedName()
    {
        return qualifiedName;
    }

    /**
     *
     */
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
        buf.append("TypeName("); //NOI18N
        buf.append(scope);
        buf.append(", "); //NOI18N
        buf.append(type);
        buf.append(", "); //NOI18N
        buf.append(qualifiedName);
        buf.append(")"); //NOI18N
        return buf.toString();
    }
}

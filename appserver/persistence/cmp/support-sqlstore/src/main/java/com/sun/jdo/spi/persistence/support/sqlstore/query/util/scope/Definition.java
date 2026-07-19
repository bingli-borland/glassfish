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
 * Definition.java
 *
 * Created on March 8, 2000
 */

package com.sun.jdo.spi.persistence.support.sqlstore.query.util.scope;

import java.util.ResourceBundle;

import com.astra.enterprise.persistence.common.I18NHelper;

import com.sun.jdo.spi.persistence.support.sqlstore.query.util.type.Type;

/**
 * Super class of all possible identifier definitions
 *
 * @author  Michael Bouschen
 * @version 0.1
 */
public abstract class Definition
{
    /**
     * I18N support
     */
	protected final static ResourceBundle messages = 
            I18NHelper.loadBundle(Definition.class);
    
    /**
     * Scope level of the definition
     */
    protected int scope;

    /**
     * Type of the identifier
     */
    protected Type type;

    /**
     * Creates a new definition.
     * A definition contains at least the type of the identifier.
     * @param type type of the declared identifier
     */
    public Definition (Type type)
    {
        this.type = type;
    }

    /**
     * Set the scope of the identifier's definition.
     */
    public void setScope(int scope)
    {
        this.scope = scope;
    }

    /**
     * Returns the scope of the identifier's definition.
     */
    public int getScope()
    {
        return scope;
    }

    /**
     * Returns the type of the identifiers's definition.
     */
    public Type getType()
    {
        return type;
    }
	
    /**
     * Returns the name of the definition.
     */
    public abstract String getName();
}

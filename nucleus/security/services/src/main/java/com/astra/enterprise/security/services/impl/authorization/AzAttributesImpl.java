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


package com.astra.enterprise.security.services.impl.authorization;

import com.astra.enterprise.security.services.api.authorization.AzAttributes;
import com.astra.enterprise.security.services.impl.common.AttributesImpl;

/**
 * <code>AzAttributesImpl</code> implements AzAttributes to provide an abstract
 * layer specifically for Authorization attributes.
 */
public abstract class AzAttributesImpl extends AttributesImpl implements AzAttributes {

    private final String name;


    /**
     * Copy constructor
     *
     * @param other The copy source
     */
    public AzAttributesImpl( AzAttributesImpl other ) {
        super( other );

        this.name = other.getName();
    }


    /**
     * Constructor
     * @param name The name of this collection.
     * @throws IllegalArgumentException Given name is null or empty
     */
    public AzAttributesImpl( String name ) {

        if ( null == name ) {
            throw new IllegalArgumentException( "Illegal null name given." );
        }

        name = name.trim();
        if ( name.isEmpty() ) {
            throw new IllegalArgumentException( "Illegal empty name given." );
        }

        this.name = name;
    }

    /**
     * Determines a name to denote this collection of attributes.
     * <p>
     * For example, this name may be used to qualify attributes by collection
     * type in XACML.
     *
     * @return The collection name
     * @see com.astra.enterprise.security.services.api.authorization.AzAttributes#getName()
     */
    @Override
    public String getName() {
        return name;
    }
}

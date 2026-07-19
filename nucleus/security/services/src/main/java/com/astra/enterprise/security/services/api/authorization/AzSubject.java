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


package com.astra.enterprise.security.services.api.authorization;


import javax.security.auth.Subject;

/**
 * Extends the AzAttributes interface to provide a type-safe interface for Subject attributes.
 */
public interface AzSubject extends AzAttributes {

    /**
     * The name of this collection. For example, this name may be used to
     * qualify attributes by collection type in XACML.
     */
    String NAME = "SUBJECT";


    /**
     * Determines the <code>{@link javax.security.auth.Subject}</code>
     * represented by this AzSubject.
     * @return The represented Subject
     */
    Subject getSubject() ;
}

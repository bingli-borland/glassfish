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

import com.astra.enterprise.security.services.api.authorization.AzSubject;

import javax.security.auth.Subject;

public final class AzSubjectImpl extends AzAttributesImpl implements AzSubject {

    final private Subject subject;

    /**
     * Constructor
     *
     * @param subject The represented subject
     * @throws IllegalArgumentException Given subject was null
     */
    public AzSubjectImpl( Subject subject )  {
        super(NAME);

        if ( null == subject ) {
            throw new IllegalArgumentException("Illegal null Subject.");
        }
        this.subject = subject;
    }


    /**
     * Determines the <code>{@link javax.security.auth.Subject}</code>
     * represented by this AzSubject.
     * @return The represented Subject.
     */
    @Override
    public final Subject getSubject() {
        return subject;
    }


    @Override
    public String toString() {
        return subject.toString();
    }
}

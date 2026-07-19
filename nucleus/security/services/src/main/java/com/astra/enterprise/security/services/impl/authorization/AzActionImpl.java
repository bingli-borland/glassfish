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

import com.astra.enterprise.security.services.api.authorization.AzAction;

public final class AzActionImpl extends AzAttributesImpl implements AzAction {

    private final String action;


    /**
     * Constructor
     *
     * @param action The represented action, null or "*" to represent all actions
     */
    public AzActionImpl( String action )  {
        super( NAME );

        if ( "*".equals( action ) ) {
            action = null;
        }
        this.action = action;
    }


    /**
     * Determines the action represented as a string.
     * @return The represented action, null represents all actions
     * @see com.astra.enterprise.security.services.api.authorization.AzAction#getAction()
     */
    @Override
    public String getAction() {
        return action;
    }


    /**
     * Determines the represented action, "*" represents all actions
     * @return The represented action.
     */
    @Override
    public String toString() {
        return action == null ? "*" : action;
    }
}

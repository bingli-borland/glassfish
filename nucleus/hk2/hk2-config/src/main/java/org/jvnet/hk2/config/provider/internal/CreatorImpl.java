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


package org.jvnet.hk2.config.provider.internal;

import org.glassfish.hk2.api.ServiceLocator;

/**
 * @author jwells
 *
 */
public class CreatorImpl<T> implements Creator<T> {
    private final Class<?> c;
    private final ServiceLocator locator;
    
    /**
     * 
     * @param c
     * @param locator
     * @param metadata
     * @param d
     */
    public CreatorImpl(Class<?> c, ServiceLocator locator) {
        this.c = c;
        this.locator = locator;
    }

    /* (non-Javadoc)
     * @see org.jvnet.hk2.component.Creator#create(org.jvnet.hk2.component.Inhabitant)
     */
    @SuppressWarnings("unchecked")
    @Override
    public T create() {
        return (T) locator.createAndInitialize(c);
    }    
}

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

import org.glassfish.hk2.api.MultiException;

/**
 * Encapsulates how to create an object.
 *
 * <p>
 * Signature-wise it's the same as {@link Inhabitant}
 * but it carries an additional meaning.
 *
 * @author Kohsuke Kawaguchi
 * @see Creators
 */
public interface Creator<T> {

    /**
     * Creates a new instance.
     *
     * The caller is supposed to call the {@link Creator#initialize(Object, Inhabitant)}
     * right away. This 2-phase initialization allows us to handle
     * cycle references correctly
     */
    T create() throws MultiException;
}

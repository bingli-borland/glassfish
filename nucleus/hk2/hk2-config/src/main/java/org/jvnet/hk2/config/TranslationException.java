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


package org.jvnet.hk2.config;

/**
 * Indicates a failure in {@link Translator#translate(String)}.
 *
 * <p>
 * This is an user error, so must be reported nicely.
 *  
 * @author Kohsuke Kawaguchi
 */
public class TranslationException extends ConfigurationException {
    /**
     * For serialization
     */
    private static final long serialVersionUID = 6741868870550095623L;

    public TranslationException(String message) {
        super(message);
    }

    public TranslationException(String message, Throwable cause) {
        super(message, cause);
    }
}

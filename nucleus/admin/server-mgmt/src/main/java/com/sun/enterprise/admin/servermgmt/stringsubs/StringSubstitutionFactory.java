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


package com.sun.enterprise.admin.servermgmt.stringsubs;

import java.io.InputStream;

import com.sun.enterprise.admin.servermgmt.stringsubs.impl.StringSubstitutionEngine;

/**
 * Factory class to create {@link StringSubstitutor} object.
 */
public abstract class StringSubstitutionFactory {
    /**
     * Create a {@link StringSubstitutor} object.
     *
     * @param stringsubs An input stream of string substitution file.
     * @return An object facilitate string substitution process.
     * @throws StringSubstitutionException If the input stream is invalid
     *  or any exception occurs during parsing or in validation.
     */
    public static StringSubstitutor createStringSubstitutor(InputStream stringsubs)
            throws StringSubstitutionException {
        return new StringSubstitutionEngine(stringsubs);
    }
}

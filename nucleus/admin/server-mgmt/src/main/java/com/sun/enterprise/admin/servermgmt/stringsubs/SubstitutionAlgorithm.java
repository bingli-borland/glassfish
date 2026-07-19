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

/**
 * Algorithm to perform the string substitution.
 */
public interface SubstitutionAlgorithm {

    /**
     * Perform's string substitution.
     * <p> Reads the character stream from the given {@link Substitutable} object,
     *  perform substitution and writes it back to the object.
     * </p>
     *
     * @param substituable Provide input and output stream.
     * @throws StringSubstitutionException If any error occurs during substitution operation.
     */
    void substitute(Substitutable substituable) throws StringSubstitutionException;
}

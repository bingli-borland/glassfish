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


package com.sun.jdo.spi.persistence.support.ejb.codegen;

/**
 * The Generator exception is thrown whenever there is an error in 
 * generating the stubs and skeletons and other related files.
 */

public class GeneratorException extends java.lang.Exception {
    /**
     * Constructs the Generator exception with the specified string.
     * @param s the string description
     */
    public GeneratorException(String s) {
	super(s);
	this.reason = s;
    }

    /**
     * Return the string representation of the exception.
     * @return the string representation of the exception.
     */
    public String toString() {
	return reason;
    }

    /**
     * @serial XXX needs doc
     */
    private String reason;
}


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


package com.astra.enterprise.admin.rest.generator;

/**
 * Exception during generation process. 
 * @author Mitesh Meswani
 */
public class GeneratorException extends RuntimeException {
    public GeneratorException(Exception cause) {
        super(cause);
    }

    public GeneratorException(String message) {
        super(message);
    }
}

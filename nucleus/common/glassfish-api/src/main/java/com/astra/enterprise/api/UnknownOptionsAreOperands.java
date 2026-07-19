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


package com.astra.enterprise.api;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * If this annotation is applied to a command class, the asadmin client will
 * treat any unknown option on the command line as the start of the operands.
 * This is used by the create-jvm-options and delete-jvm-options commands so
 * that operands of the form "-Dfoo=bar" are not considered options.
 *
 * @author Bill Shannon
 */
@Retention(RUNTIME)
@Target({TYPE})
public @interface UnknownOptionsAreOperands {
}

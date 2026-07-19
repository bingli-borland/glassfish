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


package com.sun.enterprise.config.serverbeans.customvalidators;

import java.lang.annotation.Target;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.ElementType;
import javax.validation.Constraint;
import javax.validation.Payload;

/**
 * ContextRootCheck constraint to verify a context root attribute is not a duplicate for a virtual server.
 *
 * @author Amy Roh
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Constraint(validatedBy = ContextRootCheckValidator.class)
public @interface ContextRootCheck {

    String message() default "Virtual server already has an application loaded at this context path therefore this application cannot be loaded at this context path on this virtual server";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

}

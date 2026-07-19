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
 * NotTargetKeyword constraint to verify a name attribute is not a reserved
 * word like 'domain'.
 *
 * @author Joe Di Pol
 */
@Target({ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy=NotTargetKeywordValidator.class)
public @interface NotTargetKeyword {
    String message() default "Name must not be a reserved word";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}

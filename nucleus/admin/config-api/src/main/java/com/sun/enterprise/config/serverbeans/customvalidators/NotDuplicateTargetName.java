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
import javax.validation.ConstraintValidator;
import javax.validation.Constraint;
import javax.validation.Payload;

/**
 * NotDuplicateTargetName class-level constraint to verify that the name
 * attribute is not already in use by another target (cluster, instance,
 * node, config).
 *
 * @author Joe Di Pol
 */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy=NotDuplicateTargetNameValidator.class)
public @interface NotDuplicateTargetName {

    String message() default "Name is already used by another instance, cluster, config or node";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}

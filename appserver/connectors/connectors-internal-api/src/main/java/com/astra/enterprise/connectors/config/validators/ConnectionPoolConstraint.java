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


package com.astra.enterprise.connectors.config.validators;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.lang.annotation.Documented;
import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;
import javax.validation.Constraint;
import javax.validation.Payload;

/**
 * User defined constraint for Jdbc/Connector Connection Pools. 
 * 
 * Different validations are done based on the value and appropriate error 
 * messages are displayed in case of failure.
 * 
 * @author Shalini M
 */
@Retention(RUNTIME)
@Target({METHOD, FIELD, TYPE})
@Documented
@Constraint(validatedBy = ConnectionPoolValidator.class)
public @interface ConnectionPoolConstraint {
    String message() default "{value}";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
    ConnectionPoolErrorMessages value();
}

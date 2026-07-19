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


package com.astra.enterprise.grizzly.config.dom;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.lang.annotation.Documented;
import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;
import javax.validation.Constraint;
import javax.validation.Payload;

/**
 * Constraint validates the data is within the range of min to max or ${...} or null.
 *
 * @author Shing Wai Chan
 */
@Retention(RUNTIME)
@Target({FIELD, METHOD})
@Documented
@Constraint(validatedBy = RangeValidator.class)
public @interface Range {
    int min() default 0;
    int max() default 0;

    String message() default "must be between {min} and {max} or property substitution (a string starting with \"${\" and ending with \"}\"";

    Class<? extends Payload>[] payload() default {};

    Class<?>[] groups() default {};
}

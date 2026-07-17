/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.jdbc.config.validators;

import java.lang.annotation.Retention;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * List of @ConnectionPoolConstraint
 * 
 * @author Shalini M
 */
@Retention(RUNTIME)
public @interface JdbcConnectionPoolConstraints {
    JdbcConnectionPoolConstraint[] value();
}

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


package com.astra.enterprise.api.admin;

import java.lang.annotation.*;

/**
 * Annotation used to indicate what type of failure action should be performed if the
 * annotated method was to return a failure error code or throw an exception.
 *
 * @author Jerome Dochez
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface IfFailure {

    /**
     * Returns the intent action to perform if the annotated method does not execute
     * successfully (expressed by a faulty error code or an exception thrown).
     *
     * @return the intent action to perform 
     */
    FailurePolicy value();
}

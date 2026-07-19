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

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.util.HashSet;


/**
 * Validation logic for NotTargetKeyword constraint
 *
 * @author Joe Di Pol
 */
public class NotTargetKeywordValidator implements ConstraintValidator<NotTargetKeyword, String> {

    static private final HashSet<String> keywords = new HashSet<String>(5);
    static {
        // Add keywords here
        keywords.add("domain");
    }

    @Override
    public void initialize(NotTargetKeyword constraintAnnotation) {
            //no initialization needed
    }

    @Override
    public boolean isValid(String name, ConstraintValidatorContext context ) {
        if ( name == null) return true;
        return !keywords.contains(name);
    }
}

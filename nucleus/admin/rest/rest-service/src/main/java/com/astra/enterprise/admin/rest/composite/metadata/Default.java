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


package com.astra.enterprise.admin.rest.composite.metadata;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import javax.inject.Qualifier;

/**
 *
 * @author jdlee
 */
@Qualifier
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Default {
    // Revert to the following once the JDK issue on the Hudson nodes is resolved
    // Class<? extends DefaultsGenerator> generator() default DefaultsGenerator.class;
    // or
    // Class<? extends DefaultsGenerator> generator() default NoopDefaultsGenerator.class;
    Class<?> generator() default Void.class;
    boolean useContext() default false;
    String value() default "";

    static class NoopDefaultsGenerator implements DefaultsGenerator {
    @Override
    public Object getDefaultValue(String propertyName) {
        return null;
    }
}
}

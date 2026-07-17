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


package com.astra.enterprise.api.admin;

import java.lang.annotation.Annotation;

/** Interface denoting administrative commands that provide their
 * {@code Progress} annotation. It must be considered as Managed using
 * {@code Managed} annotation or by {@code CommandModelProvider}
 *
 * @author martinmares
 */
public interface ProgressProvider {
    
    public Progress getProgress();
    
    public static class Utils {
        public static Progress provide(final String name, final int totalStepCount) {
            return new Progress() {
                @Override
                public String name() {
                    return name;
                }
                @Override
                public int totalStepCount() {
                    return totalStepCount;
                }
                @Override
                public Class<? extends Annotation> annotationType() {
                    return Progress.class;
                }
            };
        }
        
    }
    
}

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


package com.sun.enterprise.util;

import java.lang.annotation.Annotation;
import com.astra.enterprise.api.admin.ManagedJob;

/**  Place for handy annotation utils.
 *
 * @author mmares
 */
public class AnnotationUtil {
    
    /** If annotation is present on given type or on annotation which is
     * on given type.
     */
    public static boolean presentTransitive(Class<? extends Annotation> annotationClass, Class type) {
        if (type == null) {
            return false;
        }
        if (type.isAnnotationPresent(annotationClass)) {
            return true;
        }
        //Search for annotated annotations
        for (Annotation anno : type.getAnnotations()) {
            if (anno.annotationType().isAnnotationPresent(ManagedJob.class)) {
                return true;
            }
        }
        return false;
    }
    
}

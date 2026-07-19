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


package com.sun.enterprise.deployment.annotation.introspection;

/**
 * This interface allows custom annotation scanner to be created.
 *
 * @author Qingqing Ouyang
 */
public interface CustomAnnotationScanner {

    /**
     * Test if the passed constant pool string is a reference to
     * a Type.TYPE annotation of a component defined in this scanner
     *
     * @String the constant pool info string 
     * @return true if it is an annotation reference
     */
    public boolean isAnnotation(String value);
}

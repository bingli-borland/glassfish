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

import org.jvnet.hk2.annotations.Contract;

import java.util.Set;

/**
 * This interface allows custom annotation scanner to be created.
 *
 * @author Qingqing Ouyang
 */
@Contract
public interface AnnotationScanner {

    /**
     * Test if the passed constant pool string is a reference to
     * a Type.TYPE annotation of a component defined in this scanner
     *
     * @String the constant pool info string 
     * @return true if it is an annotation reference
     */
    public boolean isAnnotation(String value);

    /**
     * Returns a list of FQCN of annotations we are interested in.
     *
     * @return a list of fully qualified class name list of annotations.
     */
    public Set<String> getAnnotations();

}

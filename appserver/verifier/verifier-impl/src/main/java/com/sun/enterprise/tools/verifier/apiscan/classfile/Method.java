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


package com.sun.enterprise.tools.verifier.apiscan.classfile;

import java.util.Collection;

/**
 * @author Sanjeeb.Sahoo@Sun.COM
 */
public interface Method {
    /**
     * @return the {@link ClassFile} this method belongs to.
     */
    ClassFile getOwningClass();

    /**
     * @return the name of the method.
     */
    String getName();

    /**
     * @return return the descriptor, e.g. ([Ljava.lang.String;)V
     */
    String getDescriptor();

    /**
     * @return return the access flags.
     */
    int getAccess();

    /**
     * Used only when method's parameters or return type use generics.
     * @return
     */
    String getSignature();

    /**
     * @return the internal names of the method's exception classes. May be null.
     */
    String[] getExceptions();

    /**
     *
     * @return an unmodifiable collection of method references representing
     * the methods that are invoked directly (i.e. not recurssively) from this
     * method.
     */
    Collection<MethodRef> getReferencedMethods();

    /**
     *
     * @return an unmodifiable collection of class names in external format
     * representing the classes that are directly (i.e. not recurssively)
     * referenced by this method.
     */
    Collection<String> getReferencedClasses();

    /**
     * @return a reference that represents this method.
     */
    MethodRef getSelfReference();

    /**
     *
     * @return true if this is a native method else false
     */
    boolean isNative();

}

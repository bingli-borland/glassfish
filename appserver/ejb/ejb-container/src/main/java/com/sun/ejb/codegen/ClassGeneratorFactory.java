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


package com.sun.ejb.codegen;


/** Convenience interface that defines a factory for ClassGenerator instances.
 * It puts the class name of the generated class in a single place.
 * It must always be the case that evaluate().name().equals( className() ).
 */
public interface ClassGeneratorFactory
{
    String className() ;

    void evaluate();
}

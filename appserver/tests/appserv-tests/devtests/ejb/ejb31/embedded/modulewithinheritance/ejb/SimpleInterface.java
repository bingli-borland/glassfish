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


package org.glassfish.tests.ejb.sample;

/**
 * @author mvatkina
 */
@javax.ejb.Local
public interface SimpleInterface {

    public String saySomething() ;

    public String testJPA() ;

}

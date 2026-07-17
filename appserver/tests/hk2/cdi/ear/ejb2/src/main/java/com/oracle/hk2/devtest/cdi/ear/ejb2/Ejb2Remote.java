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


package com.oracle.hk2.devtest.cdi.ear.ejb2;

/**
 * @author jwells
 *
 */
public interface Ejb2Remote {
    public boolean isEjb2HK2ServiceAvailable();
    
    public boolean isEjb1HK2ServiceAvailable();
    
    public boolean isLib1HK2ServiceAvailable();

}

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


package com.oracle.hk2.devtest.cdi.ear.ejb2;

import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.inject.Inject;

import com.oracle.hk2.devtest.cdi.ear.ejb1.Ejb1HK2Service;
import com.oracle.hk2.devtest.cdi.ear.lib1.Lib1HK2Service;

/**
 * 
 * @author jwells
 *
 */
@Stateless
@Remote(Ejb2Remote.class)
public class Ejb2 implements Ejb2Remote {
    @Inject
    private Ejb1HK2Service ejb1Service;
    
    @Inject
    private Lib1HK2Service lib1Service;
    
    @Inject
    private Ejb2HK2Service ejb2Service;

    @Override
    public boolean isEjb2HK2ServiceAvailable() {
        return (ejb2Service != null);
    }

    @Override
    public boolean isEjb1HK2ServiceAvailable() {
        return (ejb1Service != null);
    }

    @Override
    public boolean isLib1HK2ServiceAvailable() {
        return (lib1Service != null);
    }
}

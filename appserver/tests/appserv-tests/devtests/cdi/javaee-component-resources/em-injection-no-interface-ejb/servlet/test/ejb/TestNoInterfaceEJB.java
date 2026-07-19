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


package test.ejb;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.inject.Inject;

@Stateless
public class TestNoInterfaceEJB extends TestSuperClass {
    @Inject 
    EntityManager em;

    public String m2() {
        System.out.println("TestNoInterfaceEJB::m2");
        if (em == null ) return "EntityManager injection failed";
        return "Hello:m2";
    }

}

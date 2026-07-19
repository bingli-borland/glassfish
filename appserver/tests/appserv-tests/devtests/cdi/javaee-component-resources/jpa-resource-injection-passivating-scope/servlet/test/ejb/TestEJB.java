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

import javax.ejb.Stateful;
import javax.inject.Inject;
import javax.persistence.EntityManager;

import test.beans.artifacts.TestDatabase;

@Stateful
public class TestEJB{

    @Inject
    @TestDatabase
    transient EntityManager em;

    public String test() {
        String s = "";
        em.isOpen();//use the EM
        if(em == null) s += "EntityManager injection into TestEJB failed";
        return s;
    }

}

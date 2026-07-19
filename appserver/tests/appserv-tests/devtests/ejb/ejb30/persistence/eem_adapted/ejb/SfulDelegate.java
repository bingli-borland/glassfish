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


package com.sun.s1asdev.ejb.ejb30.persistence.eem_adapted;

import javax.ejb.EJBLocalObject;

import javax.persistence.EntityManager;

public interface SfulDelegate
    extends EJBLocalObject {

    Person getPerson();

    Person createPerson(String name, String data);

    Person find(String name);

    boolean remove(String name);
    
    EntityManager getEM();

}

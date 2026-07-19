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


package com.sun.s1asdev.ejb.ejb30.persistence.context;

import javax.ejb.Remote;

@Remote
public interface Sless {

    void createPerson(String name);

    Person findPerson(String name);
    Person nonTxFindPerson(String name);
    void nonTxTest2(String name);

    void removePerson(String name);

}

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


package com.sun.s1asdev.ejb.ejb30.persistence.extendedem;

import javax.ejb.Remote;

@Remote
public interface Sful {

    void createPerson(String name);

    Person findPerson();

    boolean removePerson();

    Person nonTxFindPerson();

    boolean refreshAndFindPerson();

}

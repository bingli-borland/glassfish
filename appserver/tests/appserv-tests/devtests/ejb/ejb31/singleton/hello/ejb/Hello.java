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


package com.acme;

public interface Hello {

    String hello();

    @javax.ejb.Asynchronous
    void async();

    void test_Err_or(String s1, String s2);

}

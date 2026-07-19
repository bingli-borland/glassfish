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


package com.acme;

import javax.enterprise.context.*;

@RequestScoped
public class Foo {

    static int count = 0;

    int id = 0;

    public Foo() {
	id = count;
	count++;
    }

    public String toString() {
	return "Foo" + id;
    }

}

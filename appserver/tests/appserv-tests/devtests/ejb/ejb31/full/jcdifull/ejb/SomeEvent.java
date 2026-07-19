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

public class SomeEvent {

    private int someInt;

    public SomeEvent(int i) { 
	someInt = i;
    }

    public String toString() {
	return "" + someInt;
    }
}

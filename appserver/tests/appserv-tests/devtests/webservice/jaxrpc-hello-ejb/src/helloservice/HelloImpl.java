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


package helloservice;

import java.io.*;


public class HelloImpl implements HelloIF {
    public String message = "Hello ";

    public String sayHello(String s) {
        return message + s;
    }
}

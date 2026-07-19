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


package com.sun.enterprise.v3.admin;

/**
 * HK2 has an Injection Manager.  CommandRunner makes an instance of this Injection
 * Manager and overrides/overrides some methods.  Now we throw an Exception out.  If it
 * is a ComponentException and if the field is optional -- HK2 swallows the
 * Exception.
 * So, instead, we throw this RuntimeException and HK2 will propagate it back as
 * a wrapped Exception.
 * Then we look at the cause and pull out the real error message.
 * @author bnevins
 */
class CommandNotFoundException extends RuntimeException{

    CommandNotFoundException(String msg) {
        super(msg);
    }

}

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


package test.beans;

/**
 * @author <a href="mailto:phil.zampino@oracle.com">Phil Zampino</a>
 */
public class FooImpl implements Foo {

    @Override
    public String value() {
        return getClass().getName();
    }

}

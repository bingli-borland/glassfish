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


package com.sun.enterprise.admin.remote;


/**
 * The Header class stores a name/value pair to represent headers.
 *
 * @author John Mani
 */

public final class Header {

    /**
     * The name of the header.
     */
    private final String name;

    /**
     * The value of the header.
     */
    private final String value;

    /**
     * Construct a Header object.
     *
     * @param name      name of the header
     * @param value     value of the header
     */
    public Header(String name, String value) {
        this.name = name;
        this.value = value;
    }

    /**
     * Returns the name of this header.
     *
     * @return          name of the header
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the value of this header.
     *
     * @return          value of the header
     */
    public String getValue() {
        return value;
    }
}

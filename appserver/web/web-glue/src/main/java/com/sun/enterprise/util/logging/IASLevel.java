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


package com.sun.enterprise.util.logging;

import java.util.logging.Level;


/**
 * Class IASLevel
 */
public class IASLevel extends Level
{

    /**
     * Constructor IASLevel
     *
     *
     * @param name
     * @param value
     */
    protected IASLevel(String name, int value) {
        super(name, value);
    }

    /**
     * Field
     */
    public static final IASLevel ALERT = new IASLevel("ALERT", 1100);

    /**
     * Field
     */
    public static final IASLevel FATAL = new IASLevel("FATAL", 1200);
}

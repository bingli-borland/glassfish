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


package com.astra.enterprise.batch;

import com.astra.enterprise.api.Param;

/**
 * @author Mahesh Kannan
 *
 */
public abstract class AbstractLongListCommand
    extends AbstractListCommand {

    @Param(name = "long", shortName = "l", optional = true)
    protected boolean useLongFormat;

    @Override
    protected final boolean supportsLongFormat() {
        return useLongFormat;
    }
}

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


package com.astra.enterprise.config.support;

import com.astra.enterprise.api.Param;
import org.jvnet.hk2.annotations.Service;

@Service
public class TargetAndNameBasedResolver extends TargetBasedResolver {
    @Param(primary = true)
    String name = "";

    @Override
    public String getName() {
        return name;
    }
}

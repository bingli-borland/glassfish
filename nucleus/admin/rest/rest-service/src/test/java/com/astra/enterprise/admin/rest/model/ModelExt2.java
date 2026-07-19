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


package com.astra.enterprise.admin.rest.model;

import com.astra.enterprise.admin.rest.composite.RestModelExtension;

/**
 *
 * @author jdlee
 */
@RestModelExtension(parent="com.astra.enterprise.admin.rest.model.BaseModel")
public interface ModelExt2 {
    String getExt2();
    void setExt2(String ext2);
}

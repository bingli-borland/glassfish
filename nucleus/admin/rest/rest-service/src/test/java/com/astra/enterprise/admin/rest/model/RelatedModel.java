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


package com.astra.enterprise.admin.rest.model;

import com.astra.enterprise.admin.rest.composite.RestModel;

public interface RelatedModel {
    public String getId();
    public void setId(String id);

    public String getDescription();
    public void setDescription(String desc);
}

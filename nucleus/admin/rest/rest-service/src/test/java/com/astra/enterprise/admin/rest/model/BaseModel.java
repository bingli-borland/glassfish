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

import java.util.List;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import com.astra.enterprise.admin.rest.composite.RestModel;
import com.astra.enterprise.admin.rest.composite.metadata.AttributeReference;
import com.astra.enterprise.admin.rest.composite.metadata.CreateOnly;

public interface BaseModel extends RestModel {
    @NotNull
    String getName();
    void setName(String name);

    int getCount();
    void setCount(int count);

    @Min(10)
    @Max(15)
    int getSize();
    void setSize(int size);

    List<RelatedModel> getRelated();
    void setRelated(List<RelatedModel> related);

    @AttributeReference(bean="com.sun.enterprise.config.serverbeans.Cluster", attribute="ConfigRef")
    String getConfigRef();
    void setConfigRef(String value);

    String[] getStringArray();
    void setStringArray(String[] array);

    @CreateOnly
    String getCreateOnly();
    void setCreateOnly(String value);
}

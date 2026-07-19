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

import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import com.astra.enterprise.admin.rest.composite.RestModel;
import com.astra.enterprise.admin.rest.utils.JsonUtil;

/**
 * Used to return a standard REST response body that contains a single entity
 * @author tmoreau
 */
public class RestModelResponseBody<T extends RestModel> extends ResponseBody {
    private T entity;

    public RestModelResponseBody() {
        super();
    }

    public RestModelResponseBody(boolean includeResourceLinks) {
        super(includeResourceLinks);
    }

    public T getEntity() {
        return entity;
    }

    public RestModelResponseBody<T> setEntity(T entity) {
        this.entity = entity;
        return this;
    }

    @Override
    protected void populateJson(JSONObject object) throws JSONException {
        super.populateJson(object);
        if (getEntity() != null) {
            object.put("item", JsonUtil.getJsonObject(getEntity()));
        }
    }
}

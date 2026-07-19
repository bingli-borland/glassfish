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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import com.astra.enterprise.admin.rest.composite.RestModel;

/**
 *
 * @author jdlee
 */
public class LegacySseResponseBody<T extends RestModel> extends RestModelResponseBody<T> {

    private Map<String, List<String>> headers = new HashMap<String, List<String>>();

    public LegacySseResponseBody() {
        super();
    }

    public LegacySseResponseBody(boolean includeResourceLinks) {
        super(includeResourceLinks);
    }

    public LegacySseResponseBody<T> addHeader(String name, Object value) {
        if (value != null) {
            List<String> values = headers.get(name);
            if (values == null) {
                values = new ArrayList<String>();
                headers.put(name, values);
            }
            values.add(value.toString());
        }

        return this;
    }

    @Override
    public JSONObject toJson() throws JSONException {
        JSONObject json = super.toJson();

        if (!headers.isEmpty()) {
            JSONObject o = new JSONObject();
            for (Map.Entry<String, List<String>> entry : headers.entrySet()) {
                final String key = entry.getKey();
                for (String value : entry.getValue()) {
                    o.accumulate(key, value);
                }
            }
            json.accumulate("headers", o);
        }

        return json;
    }


}

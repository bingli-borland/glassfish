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


package com.astra.enterprise.admin.rest.provider;

import java.util.Collection;
import javax.ws.rs.Produces;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import com.astra.enterprise.admin.rest.Constants;

/**
 *
 * @author jdlee
 */
@Produces(Constants.MEDIA_TYPE_JSON)
public class CollectionWriter extends BaseProvider<Collection> {
    public CollectionWriter() {
        super(Collection.class, Constants.MEDIA_TYPE_JSON_TYPE);
    }

    @Override
    public String getContent(Collection proxy) {
        JSONArray array = new JSONArray(proxy);
        try {
            return array.toString(getFormattingIndentLevel());
        } catch (JSONException ex) {
            throw new WebApplicationException(ex, Response.Status.INTERNAL_SERVER_ERROR);
        }
    }

}

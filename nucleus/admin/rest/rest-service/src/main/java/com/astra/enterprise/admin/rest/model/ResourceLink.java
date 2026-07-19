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

import java.net.URI;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

/**
 * Describes a link from one resource to another resource.
 * Used to return links in response bodies.
 *
 * @author tmoreau
 */
public class ResourceLink {

    private String rel;
    private String title;
    private URI uri;

    public ResourceLink(String rel, String title, URI uri) {
        this.rel = rel;
        this.title = title;
        this.uri = uri;
    }

    public ResourceLink(String rel, URI uri) {
        this.rel = rel;
        this.uri = uri;
    }

    public URI getURI() {
        return this.uri;
    }

    public void setURI(URI val) {
        this.uri = val;
    }

    public String getRelationship() {
        return this.rel;
    }

    public void setRelationship(String val) {
        this.rel = val;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String val) {
        this.title = val;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject object = new JSONObject();
        object.put("rel", getRelationship());
        object.put("uri", getURI().toASCIIString());
        String t = getTitle();
        if (t != null && t.length() > 0) {
          object.put("title", t);
        }
        return object;
    }
}

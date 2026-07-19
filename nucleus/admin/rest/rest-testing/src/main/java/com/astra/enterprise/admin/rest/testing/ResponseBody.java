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


package com.astra.enterprise.admin.rest.testing;


public class ResponseBody {

    private boolean ignoreExtra = false;
    private boolean isIgnoreExtra() { return this.ignoreExtra; }
    public ResponseBody ignoreExtra(boolean val) { this.ignoreExtra = val; return this; }
    public ResponseBody ignoreExtra() { return ignoreExtra(true); }

    ArrayValue items;
    private ArrayValue getItems() { return this.items; }
    public ResponseBody items(ArrayValue val) { this.items = val; return this; }

    ObjectValue item;
    private ObjectValue getItem() { return this.item; }
    public ResponseBody item(ObjectValue val) { this.item = val; return this; }

    ArrayValue resources;
    private ArrayValue getResources() { return this.resources; }
    public ResponseBody resources(ArrayValue val) { this.resources = val; return this; }

    ArrayValue messages;
    private ArrayValue getMessages() { return this.messages; }
    public ResponseBody messages(ArrayValue val) { this.messages = val; return this; }

    public ObjectValue toObjectVal() {
        ObjectValue val = Common.objectVal();
        if (getItem      () != null) { val.put("item",      getItem      ()); }
        if (getItems     () != null) { val.put("items",     getItems     ()); }
        if (getResources () != null) { val.put("resources", getResources ()); }
        if (getMessages  () != null) { val.put("messages",  getMessages  ()); }
        return val.ignoreExtra(isIgnoreExtra());
    }
}


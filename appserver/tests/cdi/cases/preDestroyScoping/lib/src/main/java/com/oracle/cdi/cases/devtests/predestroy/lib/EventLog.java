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


package com.oracle.cdi.cases.devtests.predestroy.lib;


import javax.enterprise.context.ApplicationScoped;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;


@ApplicationScoped
public class EventLog {
    public void add(String event) {
        events.add(event);
    }

    public List<String> get() {
        return Collections.unmodifiableList(events);
    }

    public void clear() {
        events.clear();
    }

    private final List<String> events = new CopyOnWriteArrayList<String>();
}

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


package com.sun.enterprise.tools.verifier;

public class LongOption {

    protected String name;
    protected boolean argPresent;
    protected StringBuffer holder;
    protected int value;

    public LongOption(String name, boolean arg, StringBuffer hld, int val) {
        this.name = name;
        argPresent = arg;
        holder = hld;
        value = val;
    }

    public boolean getHasArg() {
        return argPresent;
    }

    public String getName() {
        return name;
    }

    public StringBuffer getHolder() {
        return holder;
    }

    public int getVal() {
        return value;
    }
}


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


package jsfinjection;
import javax.annotation.*;
import javax.sql.DataSource;

public class TestBean {

    @Resource(name="entry")
    private String entry;

    @Resource(name="jdbc/__default")
    private DataSource ds;

    public String getEntry() {
        return entry;
    }

    public int getNumber() {
        int tout = -3000;
        if (ds != null) {
            try {
                tout = ds.getLoginTimeout();
            } catch(Exception ex) {
                ex.printStackTrace();
                tout = -1000;
            }
        }
        return tout;
    }

    private boolean initCalled;

    @PostConstruct void init() {
        initCalled = true;
    }

    public boolean getInit() {
        return initCalled;
    }

}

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


package com.astra.enterprise.api.admin;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import com.astra.enterprise.api.Param;
import com.astra.enterprise.api.admin.AdminCommand;
import com.astra.enterprise.api.admin.AdminCommandContext;
import com.astra.enterprise.api.admin.WrappedAdminCommand;
import org.junit.Test;

/**
 * 
 * @author Andriy Zhdanov
 * 
 */
public class WrappedAdminCommandTest {

    /*
     * Test getParamValue from wrapped command.
     */
    @Test
    public void getParamValueTest() {
        DummyAdminCommand dac = new DummyAdminCommand();
        dac.foo = "test";
        WrappedAdminCommand wrappedCommand = new WrappedAdminCommand(dac) {
            @Override
            public void execute(AdminCommandContext context) {
                // nothing todo
            }
        };
        assertEquals("set param value", "test", CommandSupport.getParamValue(wrappedCommand, "foo"));
        // note, after resolver it must be not null
        assertNull("unset param value must be null", CommandSupport.getParamValue(wrappedCommand, "foobar"));
        assertNull("non existent param value must be null", CommandSupport.getParamValue(wrappedCommand, "dummy"));
    }

    private class DummyAdminCommand implements AdminCommand {
        @Param(optional = false)
        String foo;

        @Param(name = "bar", defaultValue = "false", optional = true)
        String foobar;

        @Override
        public void execute(AdminCommandContext context) {
        }
    }
}

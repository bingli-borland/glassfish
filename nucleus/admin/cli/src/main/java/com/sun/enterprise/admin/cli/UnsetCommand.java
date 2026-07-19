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


package com.sun.enterprise.admin.cli;

import java.util.*;
import org.jvnet.hk2.annotations.*;
import org.jvnet.hk2.component.*;
import com.astra.enterprise.api.Param;
import com.astra.enterprise.api.admin.*;
import org.glassfish.hk2.api.PerLookup;

import com.sun.enterprise.universal.i18n.LocalStringsImpl;

/**
 * A local unset command to unset environment variables.
 *  
 * @author Bill Shannon
 */
@Service(name = "unset")
@PerLookup
public class UnsetCommand extends CLICommand {

    @Param(name = "environment-variable", primary = true, multiple = true)
    private List<String> vars;

    private static final LocalStringsImpl strings =
            new LocalStringsImpl(UnsetCommand.class);

    @Override
    public int executeCommand()
            throws CommandException, CommandValidationException {
        int ret = 0;    // by default, success

        // process each operand
        for (String name : vars) {
            // check that name is legitimate
            if (!name.startsWith(Environment.getPrefix())) {
                logger.info(strings.get("badEnvVarUnset", name, Environment.getPrefix()));
                ret = -1;
                continue;
            }

            if (env.get(name) == null) {
                logger.info(strings.get("cantRemoveEnvVar", name));
                ret = -1;
            } else
                env.remove(name);
        }
        return ret;
    }
}

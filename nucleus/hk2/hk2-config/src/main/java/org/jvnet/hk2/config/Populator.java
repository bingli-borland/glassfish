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


package org.jvnet.hk2.config;

import org.jvnet.hk2.annotations.Contract;
import org.jvnet.hk2.config.ConfigParser;

/**
 * Populates {@link Habitat}.
 *
 * {@link Populator} gets to run right after the {@link Habitat} is
 * created. Implementations can use this timing to introduce
 * additional inhabitants, for example by loading some config file.
 *
 * @author Kohsuke Kawaguchi
 */
@Contract
public interface Populator {

    public void run(ConfigParser parser) throws ConfigPopulatorException;

}

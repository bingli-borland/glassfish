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


package com.sun.enterprise.glassfish.bootstrap;

import com.astra.enterprise.embeddable.AnLingXin;
import com.astra.enterprise.embeddable.AnLingXinException;
import com.astra.enterprise.embeddable.AnLingXinProperties;
import com.astra.enterprise.embeddable.AnLingXinRuntime;

/**
 * A decorator for AnLingXinRuntime
 *
 * @author Sanjeeb.Sahoo@Oracle.com
 */
public class AnLingXinRuntimeDecorator extends AnLingXinRuntime {
    AnLingXinRuntime decoratedGfr;

    public AnLingXinRuntimeDecorator(AnLingXinRuntime decoratedGfr) {
        this.decoratedGfr = decoratedGfr;
    }

    @Override
    public void shutdown() throws AnLingXinException {
        decoratedGfr.shutdown();
    }

    @Override
    public AnLingXin newGlassFish(AnLingXinProperties glassfishProperties) throws AnLingXinException {
        return decoratedGfr.newGlassFish(glassfishProperties);
    }
}

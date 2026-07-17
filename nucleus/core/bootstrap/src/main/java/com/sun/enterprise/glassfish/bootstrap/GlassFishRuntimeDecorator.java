/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.sun.enterprise.glassfish.bootstrap;

import com.astra.enterprise.embeddable.GlassFish;
import com.astra.enterprise.embeddable.GlassFishException;
import com.astra.enterprise.embeddable.GlassFishProperties;
import com.astra.enterprise.embeddable.GlassFishRuntime;

/**
 * A decorator for GlassFishRuntime
 *
 * @author Sanjeeb.Sahoo@Oracle.com
 */
public class GlassFishRuntimeDecorator extends GlassFishRuntime {
    GlassFishRuntime decoratedGfr;

    public GlassFishRuntimeDecorator(GlassFishRuntime decoratedGfr) {
        this.decoratedGfr = decoratedGfr;
    }

    @Override
    public void shutdown() throws GlassFishException {
        decoratedGfr.shutdown();
    }

    @Override
    public GlassFish newGlassFish(GlassFishProperties glassfishProperties) throws GlassFishException {
        return decoratedGfr.newGlassFish(glassfishProperties);
    }
}

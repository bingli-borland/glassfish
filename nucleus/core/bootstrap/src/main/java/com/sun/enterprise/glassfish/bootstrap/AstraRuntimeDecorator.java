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

import com.astra.enterprise.embeddable.Astra;
import com.astra.enterprise.embeddable.AstraException;
import com.astra.enterprise.embeddable.AstraProperties;
import com.astra.enterprise.embeddable.AstraRuntime;

/**
 * A decorator for AstraRuntime
 *
 * @author Sanjeeb.Sahoo@Oracle.com
 */
public class AstraRuntimeDecorator extends AstraRuntime {
    AstraRuntime decoratedGfr;

    public AstraRuntimeDecorator(AstraRuntime decoratedGfr) {
        this.decoratedGfr = decoratedGfr;
    }

    @Override
    public void shutdown() throws AstraException {
        decoratedGfr.shutdown();
    }

    @Override
    public Astra newGlassFish(AstraProperties glassfishProperties) throws AstraException {
        return decoratedGfr.newGlassFish(glassfishProperties);
    }
}

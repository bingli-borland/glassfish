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


package com.astra.enterprise.embeddable.spi;

import com.astra.enterprise.embeddable.BootstrapProperties;
import com.astra.enterprise.embeddable.GlassFishException;
import com.astra.enterprise.embeddable.GlassFishRuntime;


/**
 * This is an SPI for plugging in a GlassFishRuntime.
 * <p/>
 * By default different implementations exist to provide different runtime
 * enviornment such as Felix/Equinox based or non-OSGi based runtime.
 */
public interface RuntimeBuilder {

    /**
     * Builds a custom GlassFishRuntime with the supplied bootstrap options
     *
     * @param options
     * @return
     * @throws GlassFishException
     */
    GlassFishRuntime build(BootstrapProperties options) throws GlassFishException;

    /**
     * Returns true if this RuntimeBuilder is capable of creating a GlassFishRuntime
     * for the supplied BootstrapProperties
     *
     * @param options
     * @return
     */
    boolean handles(BootstrapProperties options);

}

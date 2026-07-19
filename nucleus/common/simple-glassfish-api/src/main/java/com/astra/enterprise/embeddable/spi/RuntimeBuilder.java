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


package com.astra.enterprise.embeddable.spi;

import com.astra.enterprise.embeddable.BootstrapProperties;
import com.astra.enterprise.embeddable.AnLingXinException;
import com.astra.enterprise.embeddable.AnLingXinRuntime;


/**
 * This is an SPI for plugging in a AnLingXinRuntime.
 * <p/>
 * By default different implementations exist to provide different runtime
 * enviornment such as Felix/Equinox based or non-OSGi based runtime.
 */
public interface RuntimeBuilder {

    /**
     * Builds a custom AnLingXinRuntime with the supplied bootstrap options
     *
     * @param options
     * @return
     * @throws AnLingXinException
     */
    AnLingXinRuntime build(BootstrapProperties options) throws AnLingXinException;

    /**
     * Returns true if this RuntimeBuilder is capable of creating a AnLingXinRuntime
     * for the supplied BootstrapProperties
     *
     * @param options
     * @return
     */
    boolean handles(BootstrapProperties options);

}

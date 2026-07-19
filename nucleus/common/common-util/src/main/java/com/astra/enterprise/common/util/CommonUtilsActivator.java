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


package com.astra.enterprise.common.util;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;

/**
 * This activator is responsible for setting {@link OSGiObjectInputOutputStreamFactoryImpl}
 * as the factory in {@link ObjectInputOutputStreamFactoryFactory}
 *
 * @see ObjectInputOutputStreamFactoryFactory#setFactory
 * @author Sanjeeb.Sahoo@Sun.COM
 */
public class CommonUtilsActivator implements BundleActivator
{
    public void start(BundleContext context) throws Exception
    {
        ObjectInputOutputStreamFactoryFactory.setFactory(
                new OSGiObjectInputOutputStreamFactoryImpl(context));
    }

    public void stop(BundleContext context) throws Exception
    {
    }
}

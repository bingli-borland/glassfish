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

import org.glassfish.hk2.api.Factory;
import org.jvnet.hk2.annotations.Service;

/**
 * @author Sanjeeb.Sahoo@Sun.COM
 */
@Service
public class ObjectInputOutputStreamFactoryFactory implements Factory<ObjectInputOutputStreamFactory>
{
    // default is non-OSGi factory
    private static ObjectInputOutputStreamFactory factory =
            new NonOSGiObjectInputOutputStreamFactoryImpl();

    /* package */ static void setFactory(ObjectInputOutputStreamFactory factory)
    {
        ObjectInputOutputStreamFactoryFactory.factory = factory;
    }

    /**
     * Use @Inject ObjectInputOutputStreamFactory factory instead, if possible.
     * @return factory
     */
    public static ObjectInputOutputStreamFactory getFactory(){
        return factory;
    }

    @Override
    public ObjectInputOutputStreamFactory provide() {
        return factory;
    }

    @Override
    public void dispose(ObjectInputOutputStreamFactory instance) {
    }
}

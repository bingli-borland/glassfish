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


package com.sun.enterprise.container.common.spi.util;

import org.jvnet.hk2.annotations.Service;

import javax.inject.Inject;
import javax.inject.Singleton;
import org.glassfish.hk2.api.PostConstruct;

import java.io.*;
import java.util.Collection;

import com.astra.enterprise.common.util.ObjectInputStreamWithLoader;

/**
 * @author Mahesh Kannan
 */
public class JavaEEObjectInputStream
    extends ObjectInputStreamWithLoader {

    private Collection<JavaEEObjectStreamHandler> handlers;

    public JavaEEObjectInputStream(InputStream ois, ClassLoader loader, boolean resolveObject,
                                    Collection<JavaEEObjectStreamHandler> handlers)
        throws IOException {
        super(ois, loader);
        super.enableResolveObject(resolveObject);
        this.handlers = handlers;
    }

    protected Object resolveObject(Object obj)
        throws IOException {

        Object result = obj;
        for (JavaEEObjectStreamHandler handler : handlers) {
            result = handler.resolveObject(obj);
            if (result != obj) {
                break;
            }
        }

        return result;
    }
}

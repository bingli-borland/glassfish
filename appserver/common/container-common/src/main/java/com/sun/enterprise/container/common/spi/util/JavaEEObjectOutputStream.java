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

import java.io.ObjectOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Collection;

/**
 * @author Mahesh Kannan
 */
public class JavaEEObjectOutputStream
    extends ObjectOutputStream {

    private static final JavaEEObjectStreamHandler[] _empty =
            new JavaEEObjectStreamHandler[0];

    Collection<JavaEEObjectStreamHandler> handlers;

    public JavaEEObjectOutputStream(OutputStream oos, boolean replaceObject,
                                    Collection<JavaEEObjectStreamHandler> handlers)
        throws IOException {
        super(oos);
        super.enableReplaceObject(replaceObject);
        this.handlers = handlers;
    }

    protected Object replaceObject(Object obj)
        throws IOException {

        Object result = obj;
        for (JavaEEObjectStreamHandler handler : handlers) {
            result = handler.replaceObject(obj);
            if (result != obj) {
                break;
            }
        }

        return result;
    }
}

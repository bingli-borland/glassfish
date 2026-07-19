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


package tests.cdi.context;

import java.lang.annotation.Annotation;

import javax.enterprise.inject.spi.BeanManager;
import javax.enterprise.util.AnnotationLiteral;
import javax.inject.Inject;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

import tests.cdi.artifacts.Destroyed;
import tests.cdi.artifacts.Initialized;

@WebListener
public class ServletContextBridge implements ServletContextListener {
    @Inject
    private BeanManager beanManager;

    public ServletContextBridge() {
    }

    /**
     * Servlet context initialized / destroyed events
     */

    public void contextDestroyed(final ServletContextEvent e) {
        fireEvent(e, DESTROYED);
    }

    public void contextInitialized(final ServletContextEvent e) {
        fireEvent(e, INITIALIZED);
    }

    private void fireEvent(final Object payload,
            final Annotation... qualifiers) {
        System.out.println("Firing event #0 with qualifiers #1" + payload
                + qualifiers);
        beanManager.fireEvent(payload, qualifiers);
    }

    private static final AnnotationLiteral<Destroyed> DESTROYED = new AnnotationLiteral<Destroyed>() {
        private static final long serialVersionUID = -1610281796509557441L;
    };

    private static final AnnotationLiteral<Initialized> INITIALIZED = new AnnotationLiteral<Initialized>() {
        private static final long serialVersionUID = -1610281796509557441L;
    };

}

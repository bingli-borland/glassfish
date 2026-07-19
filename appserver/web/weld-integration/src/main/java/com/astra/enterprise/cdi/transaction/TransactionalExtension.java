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


package com.astra.enterprise.cdi.transaction;

import javax.enterprise.inject.spi.*;

import javax.enterprise.event.Observes;
import javax.enterprise.inject.spi.Extension;

/**
 * The CDI Portable Extension for @Transactional.
 */
public class TransactionalExtension implements Extension {

    public void beforeBeanDiscovery(@Observes BeforeBeanDiscovery beforeBeanDiscoveryEvent, final BeanManager beanManager) {
        // Register the interceptors so no beans.xml is needed
        AnnotatedType annotatedType = beanManager.createAnnotatedType( TransactionalInterceptorMandatory.class );
        beforeBeanDiscoveryEvent.addAnnotatedType( annotatedType );

        annotatedType = beanManager.createAnnotatedType( TransactionalInterceptorNever.class );
        beforeBeanDiscoveryEvent.addAnnotatedType( annotatedType );

        annotatedType = beanManager.createAnnotatedType( TransactionalInterceptorNotSupported.class );
        beforeBeanDiscoveryEvent.addAnnotatedType( annotatedType );

        annotatedType = beanManager.createAnnotatedType( TransactionalInterceptorRequired.class );
        beforeBeanDiscoveryEvent.addAnnotatedType( annotatedType );

        annotatedType = beanManager.createAnnotatedType( TransactionalInterceptorRequiresNew.class );
        beforeBeanDiscoveryEvent.addAnnotatedType( annotatedType );

        annotatedType = beanManager.createAnnotatedType( TransactionalInterceptorSupports.class );
        beforeBeanDiscoveryEvent.addAnnotatedType( annotatedType );
    }

 }

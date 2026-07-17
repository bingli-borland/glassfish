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


package com.astra.enterprise.jersey.examples.jersey_cdi.resources;

import com.astra.enterprise.jersey.examples.jersey_cdi.resources.inherited.BaseResource;
import com.astra.enterprise.jersey.examples.jersey_cdi.resources.inherited.ResourceA;
import com.astra.enterprise.jersey.examples.jersey_cdi.resources.inherited.ResourceB;
import com.astra.enterprise.jersey.examples.jersey_cdi.resources.inherited.ResourceC;

import java.util.HashSet;
import java.util.Set;

import javax.ws.rs.core.Application;

/**
 *
 * @author Jonathan Benoit
 */
public class MyApplication extends Application {
    @Override
    public Set<Class<?>> getClasses() {
        final Set<Class<?>> classes = new HashSet<Class<?>>();
        // register root resource
        classes.add(MySimpleResource.class);
        classes.add(MyOtherResource.class);
        classes.add(JDCIBeanException.class);
        classes.add(JDCIBeanDependentException.class);
        classes.add(JCDIBeanSingletonResource.class);
        classes.add(JCDIBeanPerRequestResource.class);
        classes.add(JCDIBeanExceptionMapper.class);
        classes.add(JCDIBeanDependentSingletonResource.class);
        classes.add(JCDIBeanDependentPerRequestResource.class);
        classes.add(JCDIBeanDependentExceptionMapper.class);
        classes.add(HelloWorldResource.class);
        classes.add(FormResource.class);
        classes.add(FormBean.class);
        classes.add(EchoParamResource.class);
        classes.add(EchoParamFieldResource.class);
        classes.add(EchoParamConstructorResource.class);
        classes.add(BaseResource.class);
        classes.add(ResourceA.class);
        classes.add(ResourceB.class);
        classes.add(ResourceC.class);
        return classes;
    }
}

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


package com.astra.enterprise.apf.test;

import javax.inject.Inject;

import com.astra.enterprise.apf.AnnotationHandler;
import com.astra.enterprise.apf.impl.AnnotationUtils;
import org.glassfish.hk2.api.ActiveDescriptor;
import org.glassfish.hk2.api.ServiceLocator;
import org.junit.Assert;
import org.junit.Test;
import org.jvnet.hk2.testing.junit.HK2Runner;

/**
 * Tests for the AnnotationUtils
 * 
 * @author jwells
 * 
 */
public class AnnotationUtilsTest extends HK2Runner {
    @Inject
    private ServiceLocator locator;

    @Test
    public void testGetAnnotationHandlerForDescriptor() {
        {
            ActiveDescriptor<AnnotationHandler> forA =
                AnnotationUtils.getAnnotationHandlerForDescriptor(locator, ClassA.class);
            Assert.assertNotNull(forA);
            Assert.assertFalse(forA.isReified());  // not classloaded by HK2
            Assert.assertEquals(HandlerForClassA.class.getName(), forA.getImplementation());
        }
        
        {
            ActiveDescriptor<AnnotationHandler> forB =
                AnnotationUtils.getAnnotationHandlerForDescriptor(locator, ClassB.class);
            Assert.assertNotNull(forB);
            Assert.assertFalse(forB.isReified());  // not classloaded by HK2
            Assert.assertEquals(HandlerForClassB.class.getName(), forB.getImplementation());
        }
        
        {
            ActiveDescriptor<AnnotationHandler> forC =
                AnnotationUtils.getAnnotationHandlerForDescriptor(locator, ClassC.class);
            Assert.assertNull(forC);
        }
        
    }
}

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


import java.util.Set;

import javax.enterprise.inject.Any;
import javax.enterprise.inject.spi.BeanManager;
import javax.enterprise.util.AnnotationLiteral;
import javax.inject.Inject;
import javax.enterprise.inject.spi.Bean;

public class TestBeanInWebInfLib {
    @Inject
    BeanManager bm;

    @Inject
    TestBean tb;

    public String testInjection() {
        if (bm == null) {
            return "Bean Manager not injected into the TestBean in WEB-INF/lib";
        }
        System.out.println("BeanManager in WEB-INF/lib bean is " + bm);

        if (tb == null) {
            return "Injection of WAR's TestBean into the TestBean in WEB-INF/lib failed";
        }

        Set<Bean<?>> webinfLibBeans = bm.getBeans(TestBeanInWebInfLib.class,
                                                  new AnnotationLiteral<Any>() {});
        if (webinfLibBeans.size() != 1){
            return "TestBean in WEB-INF/lib is not available via the WEB-INF/lib Bean's BeanManager";
        }

        // success
        return "";
    }

}

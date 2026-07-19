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


package test.extension;

import javax.enterprise.event.Observes;
import javax.enterprise.inject.spi.*;
import javax.enterprise.context.spi.*;

import test.servlet.PortableExtensionInjectionTargetTestServlet;

import java.util.Set;

/**
 * Test for issue: 11135
 *
 * Extension sets its own injection target and check if that object is used
 * for injection
 *
 * @author Jitendra Kotamraju
 */
public class MyExtension implements Extension {
    public static boolean processAnnotatedTypeCalled = false;

    public void observe(final @Observes ProcessInjectionTarget<PortableExtensionInjectionTargetTestServlet> pit) {
        PortableExtensionInjectionTargetTestServlet.pitCalled = true;

        final InjectionTarget<PortableExtensionInjectionTargetTestServlet> it = pit.getInjectionTarget();
        pit.setInjectionTarget(new InjectionTarget<PortableExtensionInjectionTargetTestServlet>() {

            public void inject(PortableExtensionInjectionTargetTestServlet instance, CreationalContext<PortableExtensionInjectionTargetTestServlet> ctx) {
                it.inject(instance, ctx);
                instance.pitsInjectionTargetUsed = true;
            }

            public void postConstruct(PortableExtensionInjectionTargetTestServlet instance) {
                it.postConstruct(instance);
            }

            public void preDestroy(PortableExtensionInjectionTargetTestServlet instance) {
                it.preDestroy(instance);
            }

            public void dispose(PortableExtensionInjectionTargetTestServlet instance) {        
            }

            public Set<InjectionPoint> getInjectionPoints() {
                return it.getInjectionPoints();
            }

            public PortableExtensionInjectionTargetTestServlet produce(CreationalContext<PortableExtensionInjectionTargetTestServlet> ctx) {
                return it.produce(ctx);
            }

        });

    }
}

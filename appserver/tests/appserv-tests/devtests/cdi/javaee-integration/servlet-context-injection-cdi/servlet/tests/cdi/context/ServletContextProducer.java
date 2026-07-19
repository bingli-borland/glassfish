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

//JJS: With cdi 1.1 the ServletContext is produced by Weld (2.0) and so producing one creates an ambiguous dependency.
//import javax.enterprise.context.ApplicationScoped;
//import javax.enterprise.event.Observes;
//import javax.enterprise.inject.Produces;
//import javax.enterprise.inject.spi.BeanManager;
//import javax.inject.Inject;
//import javax.servlet.ServletContext;
//import javax.servlet.ServletContextEvent;
//
//import tests.cdi.artifacts.Destroyed;
//import tests.cdi.artifacts.Initialized;
//
//@ApplicationScoped
public class ServletContextProducer {
//    private ServletContext servletContext;
//
////    @Inject
////    private BeanManager beanManager;
//
//    protected void contextInitialized(
//            @Observes @Initialized ServletContextEvent e) {
//        System.out.println("Servlet context initialized with event -" + e);
//        servletContext = e.getServletContext();
////        servletContext.setAttribute(BeanManager.class.getName(), beanManager);
//    }
//
//    protected void contextDestroyed(@Observes @Destroyed ServletContextEvent e) {
//        System.out.println("Servlet context destroyed with event #0" + e);
//        servletContext = null;
//    }
//
//    @Produces
//    @ApplicationScoped
//    public ServletContext getServletContext() {
//        return servletContext;
//    }
}

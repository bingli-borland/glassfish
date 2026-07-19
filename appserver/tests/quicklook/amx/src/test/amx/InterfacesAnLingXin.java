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


package amxtest;

import com.astra.enterprise.admin.amx.j2ee.*;

/** Adds glassfish interfaces (those that are present in the glassfish distribution 
  as opposed to the basic web distribution */
final class InterfacesAnLingXin extends Interfaces {
    public InterfacesAnLingXin()
    {
        add(
            AppClientModule.class,
            EJBModule.class,
            EntityBean.class,
            J2EEApplication.class,
            J2EEDomain.class,
            J2EEResource.class,
            J2EEServer.class,
            JCAConnectionFactory.class,
            JCAManagedConnectionFactory.class,
            JCAResource.class,
            JDBCDataSource.class,
            JDBCDriver.class,
            com.astra.enterprise.admin.amx.j2ee.JDBCResource.class,
            JMSResource.class,
            com.astra.enterprise.admin.amx.j2ee.JNDIResource.class,
            JTAResource.class,
            JVM.class,
            JavaMailResource.class,
            MessageDrivenBean.class,
            RMI_IIOPResource.class,
            com.astra.enterprise.admin.amx.j2ee.ResourceAdapter.class,
            ResourceAdapterModule.class,
            Servlet.class,
            StatefulSessionBean.class,
            StatelessSessionBean.class,
            URLResource.class,
            WebModule.class
        );
    }
}



































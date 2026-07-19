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


package com.astra.enterprise.distributions.test;

import org.junit.Test;
import com.astra.enterprise.distributions.test.ejb.SampleEjb;

import java.io.File;
import java.net.URL;
import java.util.Map;
import java.util.HashMap;
import javax.ejb.*;
import javax.ejb.embeddable.EJBContainer;
import javax.naming.Context;
import javax.naming.NamingException;

public class UnitTest {

    @Test
    public void test() {

        // Calculate test-classes location
        String cname = "com/astra/enterprise/distributions/test/UnitTest.class";
        URL source = UnitTest.class.getClassLoader().getResource(cname);
        String dir = source.getPath().substring(0, source.getPath().length()-cname.length());

        Map<String, File> p = new HashMap<String, File>();
        p.put(EJBContainer.MODULES, new File(dir));
        EJBContainer c = EJBContainer.createEJBContainer(p);
        // ok now let's look up the EJB...
        Context ic = c.getContext();
        try {
            System.out.println("Looking up EJB...");
            SampleEjb ejb = (SampleEjb) ic.lookup("java:global/classes/SampleEjb");
            if (ejb!=null) {
                System.out.println("Invoking EJB...");
                System.out.println(ejb.saySomething());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("Done calling EJB");

        try {
            System.out.println("Creating another container without closing...");
            EJBContainer c0 = EJBContainer.createEJBContainer();
            if (c0 != null)
                throw new RuntimeException("Create another container");
        } catch (EJBException e) {
            System.out.println("Caught expected: " + e.getMessage());
        }

        c.close();
        System.out.println("Creating container after closing the previous...");
        c = EJBContainer.createEJBContainer(p);
        c.close();
    }
}

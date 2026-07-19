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


package com.astra.enterprise.webservices;

import org.glassfish.grizzly.servlet.ServletConfigImpl;
import org.glassfish.grizzly.servlet.ServletHandler;
import org.glassfish.grizzly.servlet.WebappContext;

import java.util.Enumeration;
import java.util.NoSuchElementException;


/**
 * This class extends the ServletAdapter and sets the servletInstance to the EjbWebServiceServlet
 * so that its service method is invoked whenever a request maps to this Adapter
 */
public class EjbWSAdapter extends ServletHandler {

    public EjbWSAdapter() {
        super(new EjbWSServletConfig(new WebappContext("EjbWSAdapter")));
        this.setServletInstance(new EjbWebServiceServlet());
        try {
            this.servletInstance.init(getServletConfig());
        } catch (Exception ignored) {
        }
    }
    
    
    // ---------------------------------------------------------- Nested Classes
    
    
    private static class EjbWSServletConfig extends ServletConfigImpl {

        private EjbWSServletConfig(WebappContext servletContextImpl) {
            super(servletContextImpl);
        }


        // ------------------------------------------ Methods from ServletConfig


        @Override
        public String getServletName() {
            return "EjbWSServlet";
        }

        @Override
        public String getInitParameter(String s) {
            return null;
        }

        @Override
        public Enumeration<String> getInitParameterNames() {
            return new Enumeration<String>() {
                @Override
                public boolean hasMoreElements() {
                    return false;
                }

                @Override
                public String nextElement() {
                    throw new NoSuchElementException();
                }
            };
        }

    } // END EjbWSServletConfig


}


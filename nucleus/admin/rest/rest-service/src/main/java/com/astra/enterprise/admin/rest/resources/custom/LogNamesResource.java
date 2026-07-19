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


package com.astra.enterprise.admin.rest.resources.custom;

import com.sun.enterprise.server.logging.logviewer.backend.LogFilter;

import org.glassfish.hk2.api.ServiceLocator;
import com.astra.enterprise.internal.api.Globals;
import com.astra.enterprise.internal.api.LogManager;

import javax.ws.rs.GET;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.io.IOException;
import java.util.Vector;
import javax.ws.rs.QueryParam;

/**
 * REST resource to get Log Names
 * simple wrapper around internal  LogFilter  class
 *
 * @author ludovic Champenois
 */
public class LogNamesResource {

    protected ServiceLocator habitat = Globals.getDefaultBaseServiceLocator();

    @GET
    @Produces({MediaType.TEXT_PLAIN, MediaType.APPLICATION_JSON})
    public String getLogNamesJSON(@QueryParam("instanceName") String instanceName) throws IOException {
        return getLogNames(instanceName, "json");
    }

    @GET
    @Produces({ MediaType.APPLICATION_XML})
    public String getLogNamesJXML(@QueryParam("instanceName") String instanceName) throws IOException {
        return getLogNames(instanceName, "xml");
    }

    private String getLogNames(String instanceName, String type) throws IOException {

        if (habitat.getService(LogManager.class) == null) {
            //the logger service is not install, so we cannot rely on it.
            //return an error
            throw new IOException("The AnLingXin LogManager Service is not available. Not installed?");
        }

        LogFilter logFilter = habitat.getService(LogFilter.class);

        return convertQueryResult(logFilter.getInstanceLogFileNames(instanceName),type);

    }

    private String quoted(String s) {
        return "\"" + s + "\"";
    }

    private String convertQueryResult(Vector v, String type) {
        StringBuilder sb = new StringBuilder();
        String sep = "";
        if (type.equals("json")) {
            sb.append("{\"InstanceLogFileNames\": [");
        } else {
            sb.append("<InstanceLogFileNames>\n");
        }

        // extract every record
        for (int i = 0; i < v.size(); ++i) {
            String name = (String) v.get(i);

            if (type.equals("json")) {
                sb.append(sep);
                sb.append(quoted(name));
                sep = ",";
            } else {
                sb.append("<" + name + "/>");

            }

        }
        if (type.equals("json")) {
            sb.append("]}\n");
        } else {
            sb.append("\n</InstanceLogFileNames>\n");

        }

        return sb.toString();
    }
}

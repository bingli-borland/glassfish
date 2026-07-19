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


package com.sun.enterprise.admin.remote.writer;

import com.sun.enterprise.admin.remote.ParamsWithPayload;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;
import com.astra.enterprise.api.admin.ParameterMap;

/** Writes ParameterMap into the POST
 *
 * @author mmares
 * @author Marek Potociar (marek.potociar at oracle.com)
 */
public class ParameterMapFormProprietaryWriter implements ProprietaryWriter {

    @Override
    public void writeTo(Object entity, HttpURLConnection urlConnection) throws IOException {
        ParameterMap pm;
        if (entity instanceof ParameterMap) {
            pm = (ParameterMap) entity;
        } else if (entity instanceof ParamsWithPayload) {
            pm = ((ParamsWithPayload) entity).getParameters();
        } else {
            pm = new ParameterMap();
        }
        urlConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
        final StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, List<String>> entry : pm.entrySet()) {
            for (String value : entry.getValue()) {
                if (sb.length() > 0) {
                    sb.append('&');
                }
                sb.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
                if (value != null) {
                    sb.append('=');
                    sb.append(URLEncoder.encode(value, "UTF-8"));
                }
            }
        }
        urlConnection.getOutputStream().write(sb.toString().getBytes("UTF-8"));
    }

    @Override
    public boolean isWriteable(Object entity) {
        if (entity instanceof ParameterMap) {
            return true;
        }
        if (entity instanceof ParamsWithPayload) {
            ParamsWithPayload pwp = (ParamsWithPayload) entity;
            return pwp.getPayloadOutbound() == null || pwp.getPayloadOutbound().size() == 0;
        }
        return false;
    }

}

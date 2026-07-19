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


package com.astra.enterprise.admin.rest.provider;

import com.sun.enterprise.v3.common.ActionReporter;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.ext.Provider;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

/**
 *
 * @author mmares
 */
@Provider
@Produces({MediaType.APPLICATION_JSON, "application/x-javascript"})
public class ActionReportJson2Provider extends ActionReportJsonProvider {

    @Override
    protected JSONObject processReport(ActionReporter ar) throws JSONException {
        JSONObject result = super.processReport(ar);
        String combinedMessage = result.optString("message");
        String msg = decodeEol(ar.getTopMessagePart().getMessage());
        if (combinedMessage != null && !combinedMessage.equals(msg)) {
            result.put("top_message", msg);
        }
        if (ar.getFailureCause() != null) {
            result.put("failure_cause", ar.getFailureCause().getLocalizedMessage());
        }
        return result;
    }
    
    
    
}

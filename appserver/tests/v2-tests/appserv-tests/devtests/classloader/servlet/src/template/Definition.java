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


package template;

import java.util.HashMap;


public class Definition {
    private HashMap params = new HashMap();

    public void setParam(Parameter p) {
        params.put(p.getName(), p);
    }

    public Parameter getParam(String name) {
        return (Parameter) params.get(name);
    }
}

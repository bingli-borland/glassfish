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


/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package extensions;

import javax.annotation.Resource;
import javax.enterprise.context.RequestScoped;

/**
 *
 * @author paulsandoz
 */
@RequestScoped
public class WebBean {
    @Resource(name="injectedResource") int injectedResource;

    public int getI() {
        return injectedResource;
    }
    
    public String get() { return "BEAN" + injectedResource; }
}

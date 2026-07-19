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

package foo;

import javax.ejb.Stateless;

/**
 *
 * @author wnevins
 */
@Stateless
public class MySessionBean implements MySessionBeanRemote {

    public String getMessage() {
        return "Message from Stateless EJB Here!!";
    }
}

/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package foo;

import javax.ejb.Remote;

/**
 *
 * @author wnevins
 */
@Remote
public interface MySessionBeanRemote {

    String getMessage();
    
}

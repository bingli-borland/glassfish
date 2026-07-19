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


package ejb32.intrfaces;

import javax.ejb.Local;
import javax.ejb.Stateful;

/*
    St7 can not be both local and remote
 */
@Stateful
@Local({St1.class, St7.class})
public class NegEJB2 implements St7 {

    public String st1() throws Exception {
        return "NegEJB2.st1";
    }

    public String st7() throws Exception {
        return "NegEJB2.st7";
    }
}

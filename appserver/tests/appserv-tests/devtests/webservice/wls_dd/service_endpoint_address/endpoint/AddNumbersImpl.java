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


package endpoint;

import javax.jws.WebService;
import javax.ejb.Stateless;
/**
 * @author Rama Pulavarthi
 */
@WebService

@Stateless
public class AddNumbersImpl {
    public int addNumbers(int n1, int n2) {
        System.out.println ("Received add request for " + n1 + " and " + n2);
        return n1 + n2;
    }
}

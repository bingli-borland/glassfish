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


package endpoint.jaxws;

import javax.jws.WebService;

@WebService(
targetNamespace="http://endpoint/jaxws")
public interface Hello {

	public String sayHello(String who);
}

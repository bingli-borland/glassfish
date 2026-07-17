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


package endpoint.ejb;

import javax.jws.WebService;

@WebService(
targetNamespace="http://endpoint/ejb")
public interface Hello {

	public String sayHello(String who);
}

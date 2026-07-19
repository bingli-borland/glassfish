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


package ejb;

import javax.ejb.Remote;

@Remote
public interface Hello {
	public String invokeSync(String msg);
	public String invokeAsyncPoll(String msg);
	public String invokeAsyncCallBack(String msg);
}

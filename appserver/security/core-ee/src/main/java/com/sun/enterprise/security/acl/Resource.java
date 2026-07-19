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


package com.sun.enterprise.security.acl;

/**
 * Abstract resource ..
 * @author Harish Prabandham
 */
abstract public class Resource {
	private String app;
	private String name;
	private String method;

	protected Resource(String app, String name, String method) {
		this.app = app;
		this.name = name;
		this.method = method;
	}

	public String getName() {
		return this.name;
	}

	public String getApplication() {
		return this.app;
	}

	public String getMethod() {
		return this.method;
	}

	public int hashCode() {
		return getClass().hashCode();
	}

	public abstract boolean implies(Resource res);
	public abstract boolean equals(Object obj);

	public String toString() {
		return getApplication() + ":" + getName() + "." + getMethod();
	}
}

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


package com.sun.enterprise.admin.util;

public interface Tokenizer
{
	public final static char	LITERAL_STRING_DELIM	= '\"';
	
	public String []			getTokens();
}


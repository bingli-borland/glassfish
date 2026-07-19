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


package com.sun.enterprise.security.auth.realm;
import com.sun.enterprise.security.BaseRealm;


/**
 * Parent class for iAS Realm classes.
 *
 *  This class no longer implements the methods of Realm, instead it extends
 *  from BaseRealm and now is only a place holder for migration and is a
 *  candidate for deprecation.
 *
 */
public abstract class IASRealm extends BaseRealm
{
}

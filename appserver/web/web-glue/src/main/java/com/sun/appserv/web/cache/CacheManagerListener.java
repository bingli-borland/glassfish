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


package com.sun.appserv.web.cache;

/**
 * listener for the CacheManager events
 */
public interface CacheManagerListener {
   /**
    * cache manager was enabled
    */
   public void cacheManagerEnabled(); 

   /**
    * cache manager was disabled
    */
   public void cacheManagerDisabled(); 
}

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


package com.astra.enterprise.ejb.deployment.descriptor.runtime;

import com.astra.enterprise.deployment.common.Descriptor;

public class PersistenceManagerInUse extends Descriptor {
    
      private String pm_identifier;
      private String pm_version;
      
      public PersistenceManagerInUse () {
        
      }
      
      public PersistenceManagerInUse(String id, String ver) {
        pm_identifier = id;
        pm_version = ver;
      }
      
      public String get_pm_identifier() {
        return pm_identifier;
      }
      
      public String get_pm_version() {
        return pm_version;
      }
      
      public void set_pm_identifier(String id) {
        pm_identifier = id;
      }
      
      public void set_pm_version(String ver) {
        pm_version = ver;
      }
      
}
      

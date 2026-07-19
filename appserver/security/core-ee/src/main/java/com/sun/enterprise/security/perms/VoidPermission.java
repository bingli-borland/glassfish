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


package com.sun.enterprise.security.perms;

import java.security.BasicPermission;
import java.security.Permission;


/**
 * a class used on permission restriction list to imply 
 * "No 'AllPermission' allowed" in permissions.xml.
 * 
 *  This permission can not imply any other permission
 */
public class VoidPermission extends BasicPermission {

     private static final long serialVersionUID = 5535516010244462567L;


     public VoidPermission() {
         this("VoidPermmission");
     }
     
     public VoidPermission(String name) {
         super(name);

     }

     
     public VoidPermission(String name, String actions) {
         super(name, actions);
     }

     
     @Override
     public boolean implies(Permission permission) {
          //always return false
          return false;
     }
}

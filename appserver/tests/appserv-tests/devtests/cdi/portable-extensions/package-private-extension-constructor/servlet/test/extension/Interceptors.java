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


package test.extension;


import javax.inject.Inject;

public class Interceptors
{
   
   @Inject
   private PackagePrivateConstructorExtension interceptorExtension;
   
   private Interceptors()
   {
   }
   
   public boolean isInterceptorEnabled(Class<?> clazz)
   {
      return interceptorExtension.getEnabledInterceptors().contains(clazz);
   }

}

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


package org.jvnet.hk2.config.provider.internal;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Set;

/**
 * Utilities for transaction config reflection.
 * 
 * @author Jeff Trent
 */
/*public*/ class ReflectionHelper {

  static <T extends Annotation> T annotation(Object obj, Class<T> annotation) {
    if (null == obj) {
      return null;
    }
    
    Class<?> clazz = obj.getClass();
    if (Proxy.isProxyClass(clazz) || clazz.isAnonymousClass()) {
      for (Class<?> iface : clazz.getInterfaces()) {
        T t = iface.getAnnotation(annotation);
        if (null != t) {
          return t;
        }
      }
      
      if (clazz.isAnonymousClass()) {
        clazz = clazz.getSuperclass();
      }
    }
    
    return clazz.getAnnotation(annotation);
  }

  @SuppressWarnings("unchecked")
  static void annotatedWith(Set<Class<?>> contracts, Object obj, Class annotation) {
    if (null != obj) {
      Class<?> clazz = obj.getClass();
      
      while (Object.class != clazz) {
        if (!clazz.isAnonymousClass()) {
          Object t = clazz.getAnnotation(annotation);
          if (null != t) {
            contracts.add(clazz);
          } else {
            annotatedWith(contracts, annotation, clazz);
          }
          
          for (Class<?> iface : clazz.getInterfaces()) {
            t = iface.getAnnotation(annotation);
            if (null != t) {
              contracts.add(iface);
            } else {
              annotatedWith(contracts, annotation, iface);
            }
          }
        }
        
        clazz = clazz.getSuperclass();
      }
    }
  }

  @SuppressWarnings("unchecked")
  private static void annotatedWith(Set<Class<?>> contracts, Class annotation, Class<?> clazz) {
    if (!Proxy.isProxyClass(clazz)) {
      Annotation[] annArr = clazz.getAnnotations();
      for (Annotation ann : annArr) {
        Class<?> x = ann.annotationType();
        Object t = x.getAnnotation(annotation);
        if (null != t) {
          contracts.add(clazz);
          return;
        }
      }
    }
  }

  static String nameOf(Object configBean) {
    String name = null;
    
    if (null != configBean) {
      try {
        Method m = configBean.getClass().getMethod("getName", (Class<?>[])null);
        name = String.class.cast(m.invoke(configBean, (Object[])null));
      } catch (Exception e) {
        // swallow
      }
    }
    
    return name;
  }

}

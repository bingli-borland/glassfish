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


package com.astra.enterprise.contextpropagation.spi;

import com.astra.enterprise.contextpropagation.ContextMap;
import com.astra.enterprise.contextpropagation.ContextViewFactory;
import com.astra.enterprise.contextpropagation.internal.Utils;

/**
 * Provides internal access to context-propagation artifacts. Application
 * developers should retrieve the ContextMap from the JNDI instead.
 */
public class ContextMapHelper {
  /**
   * 
   * @return The in-scope ContextMap.
   */
  public static ContextMap getScopeAwareContextMap() {
    return Utils.getScopeAwareContextMap();
  }
  
  /**
   * 
   * @return The in-scope instance of ContextMapPropagator so that 
   * communication protocols can ask the ContextMapPropagator to handle
   * the context propagation bytes on the wire.
   */
  public static ContextMapPropagator getScopeAwarePropagator() {
    return Utils.getScopeAwarePropagator();
  }
  
  /**
   * ViewCapable objects are created by the context propagation framework 
   * when needed using the ContextViewFactory registered against the
   * specified context name
   * @param prefixName This is the name of the context that should be instantiated
   * with the corresponding factory. 
   * @param factory A ContextViewFactory.
   */
  public static void registerContextFactoryForPrefixNamed(String prefixName, ContextViewFactory factory) {
    Utils.registerContextFactoryForPrefixNamed(prefixName, factory);
  }
}

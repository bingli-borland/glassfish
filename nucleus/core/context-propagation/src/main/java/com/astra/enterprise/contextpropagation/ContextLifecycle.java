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


package com.astra.enterprise.contextpropagation;


/**
 * Work contexts that implements this interface will be notified of 
 * context propagation lifecycle events when a context is changed, added,
 * removed, or propagated.
 */
public interface ContextLifecycle extends ViewCapable {
  /**
   * Informs the receiver that a new context is taking its place in the 
   * ContextMap
   * @param replacementContext The replacement context.
   */
  void contextChanged(Object replacementContext);
  
  /**
   * Informs this Context that it was added to the ContextMap. This 
   * notification is particularly valuable when this Context was 
   * automatically added to a ContextMap during deserialization.
   */
  void contextAdded();
  
  /**
   * Informs this Context that it was removed from the ContextMap
   */
  void contextRemoved();
  
  /**
   * Sent to a Context just before it is propagated.
   * @return The context to propagate. It could be this, another context, or
   * null if the receiver wants to prevent this context propagation.
   */
  ViewCapable contextToPropagate();
}

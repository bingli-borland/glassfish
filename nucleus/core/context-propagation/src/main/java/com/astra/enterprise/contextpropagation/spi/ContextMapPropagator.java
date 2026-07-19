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

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.astra.enterprise.contextpropagation.PropagationMode;
import com.astra.enterprise.contextpropagation.internal.AccessControlledMap;
import com.astra.enterprise.contextpropagation.wireadapters.WireAdapter;

/**
 * Used by messaging protocols to integrate with the context-propagation framework.
 */
public interface ContextMapPropagator { 
  /**
   * Transfers the entries with the specified {@link com.astra.enterprise.contextpropagation.PropagationMode}
   * from {@link com.astra.enterprise.contextpropagation.ContextMap}s,
   * in thread-local storage, to
   * the protocol {@link java.io.OutputStream} while it is
   * sending an out-bound request. This must be called at the
   * appropriate time before any thread context-switches.  This call
   * does not affect the contents of thread-local storage in any way.
   *
   * @param out The{@link java.io.OutputStream} that the protocol wants the data written to
   * @param propagationMode The {@link com.astra.enterprise.contextpropagation.PropagationMode} being
   * utilized in this call. Only entries that support that propagation mode are propagated.
   * @exception IOException if the data cannot be serialized.
   */
  public void sendRequest(OutputStream out, PropagationMode propagationMode) throws IOException;
  
  /**
   * Transfers the entries with the specified {@link com.astra.enterprise.contextpropagation.PropagationMode}
   * from {@link com.astra.enterprise.contextpropagation.ContextMap}s,
   * in thread-local storage, to
   * the protocol {@link java.io.OutputStream} while it is
   * sending an out-bound response. This must be called at the
   * appropriate time before any thread context-switches.  This call
   * does not affect the contents of thread-local storage in any way.
   *
   * @param out The{@link java.io.OutputStream} that the protocol wants the data written to
   * @param propagationMode The {@link com.astra.enterprise.contextpropagation.PropagationMode} being
   * utilized in this call. Only entries that support that propagation mode are propagated.
   * @exception IOException if the data cannot be serialized.
   */
  public void sendResponse(OutputStream out, PropagationMode propagationMode) throws IOException;
  
  /**
   * Deserializes context from an {@link java.io.InputStream} provided by
   * a protocol that is receiving a request. This must be
   * called at the appropriate time after any thread context-switches.
   * All existing thread-local contexts are overwritten, although in
   * general the thread execution model should ensure that there are
   * no existing thread-local contexts.
   * 
   * While the receiver will attempt to read all and only the context propagation
   * data, it may not do so under unusual circumstances such as when there is a
   * bug in a third-party context implementation. For that reason, if IOException
   * is thrown, the sender is responsible for positioning the stream to the point
   * immediately after the context-propagation data.
   *
   * @param in A {@link java.io.InputStream} provided by the protocol and containing the serialized contexts
   * serialized context propagation bytes and no more. 
   * @exception IOException if the data cannot be read.
   */
  public void receiveRequest(InputStream in) throws IOException;
  
  /**
   * Deserializes context from an {@link java.io.InputStream} provided by
   * a protocol that is receiving a request. This must be
   * called at the appropriate time after any thread context-switches.
   * All existing thread-local contexts with the specified propagation mode are
   * removed before the context entries are read from the specified input stream
   * <code>in</code> may be null which means that the remote server removed
   * all of the contexts with propagation modes that include the specified
   * propagation mode.
   *
   * @param in A {@link java.io.InputStream} provided by the protocol and containing the serialized contexts
   * serialized context propagation bytes and no more. Its read methods
   * must return -1 when the end of the context data has been reached
   * @param mode The {@link com.astra.enterprise.contextpropagation.PropagationMode}
   * associated to the protocol invoking this method.
   * @exception IOException if the data cannot be read.
   */
  public void receiveResponse(InputStream in, PropagationMode mode) throws IOException;
  
  /**
   * Copies the entries that have the propagation mode THREAD to this thread's
   * ContextMap.
   *
   * @param contexts an {@link ContextMapInterceptor} obtained via
   * {@link #copyThreadContexts}.
   */
  public void restoreThreadContexts(AccessControlledMap contexts);
  
  /**
   * A protocol that propagates context data can choose an alternate
   * WireAdapter, and thus a different encoding format on the wire. 
   * @param wireAdapter
   */
  public void useWireAdapter(WireAdapter wireAdapter);
}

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


package com.astra.enterprise.contextpropagation.weblogic.workarea;

import javax.naming.Context;
import javax.naming.NamingException;

import com.astra.enterprise.contextpropagation.weblogic.workarea.spi.WorkContextAccessController;
import com.astra.enterprise.contextpropagation.weblogic.workarea.spi.WorkContextMapInterceptor;



/**
 * <code>WorkContextHelper</code> allows internal users to obtain and
 * modify {@link WorkContext}s. The class APIs allow for
 * replacement of the implementation - although there are currently no
 * use-cases for this. Typical usages follow. To obtain the current
 * {@link WorkContextMap} for update:
 * <p> <pre>
 * WorkContextMap interceptor 
 *   = WorkContextHelper.getWorkContextHelper().getWorkContextMap();
 *</pre>
 *
 * To obtain a {@link com.astra.enterprise.contextpropagation.weblogic.workarea.spi.WorkContextMapInterceptor}:
 * <p> <pre>
 * WorkContextMapInterceptor interceptor 
 *   = WorkContextHelper.getWorkContextHelper().getInterceptor();
 *</pre>
 *
 * @exclude
 * @see com.astra.enterprise.contextpropagation.weblogic.workarea.WorkContextMap
 * @see com.astra.enterprise.contextpropagation.weblogic.workarea.spi.WorkContextMapInterceptor
 *
 */
public class WorkContextHelper 
{
  private static final String WORK_CONTEXT_BINDING = "WorkContextMap";
  private static final WorkContextMapImpl map = new WorkContextMapImpl();
  
  private static WorkContextHelper singleton = new WorkContextHelper();

  // Prevent outsiders creating one.
  protected WorkContextHelper() { }
  
  /**
   * Get the WorkContextHelper singleton.
   * 
   * @return A suitable WorkContextHelper implementation for client or
   * server.
   */
  public static WorkContextHelper getWorkContextHelper() {
    return singleton;
  }
  
  /**
   * Set the WorkContextHelper singleton. This should be set at startup
   * and not synchronized.
   * 
   * @param wam - a suitable WorkContextHelper implementation for client
   * or server.
   */
  public static void setWorkContextHelper(WorkContextHelper wam) {
    throw new IllegalArgumentException
      ("WorkContextHelper does not currently support replacement");
  }
  
  public WorkContextMap getWorkContextMap() {
    return map;
  }

  //This is F&F API introduced for Oracle DMS for faster WorkContext reads
  //PriviledgedWorkContextMap does a read as KernelId for the given two 
  //DMS specific WorkContext keys
  public WorkContextMap getPriviledgedWorkContextMap() {
    return WorkContextAccessController.getPriviledgedWorkContextMap(map);
  }
    
  /**
   * Get the singleton instance of the current
   * {@link com.astra.enterprise.contextpropagation.weblogic.workarea.spi.WorkContextMapInterceptor}..
   * 
   * @return A suitable WorkContextMapInterceptor implementation for
   * client or server.
   */
  public WorkContextMapInterceptor getInterceptor() {
    return map;
  }
  
  /**
   * Get the singleton thread-local instance of the current
   * {@link com.astra.enterprise.contextpropagation.weblogic.workarea.spi.WorkContextMapInterceptor}, or null if there is no
   * {@link WorkContextMap} for the current thread.
   * 
   * @return A suitable WorkContextMapInterceptor implementation for
   * client or server.
   */
  public WorkContextMapInterceptor getLocalInterceptor() {
    return map.getInterceptor();
  }

  /**
   * Create an instance of {@link
   * com.astra.enterprise.contextpropagation.weblogic.workarea.spi.WorkContextMapInterceptor} for the purposes
   * of serialization. Thread infection can be achieved via {@link
   * #setLocalInterceptor}.
   * 
   * @return A suitable WorkContextMapInterceptor implementation for
   * client or server.
   */
  public WorkContextMapInterceptor createInterceptor() {
    return new WorkContextLocalMap();
  }

  /**
   * Take an {@link com.astra.enterprise.contextpropagation.weblogic.workarea.spi.WorkContextMapInterceptor}
   * object and make it the current map. This bypasses serialization
   * schemes for the {@link WorkContextMap}. This allows callers to
   * separate serialization from thread infection and vice versa.
   */
  public void setLocalInterceptor(WorkContextMapInterceptor interceptor) {
    map.setInterceptor(interceptor);
  }

  public static void bind(Context ctx) throws NamingException {
    ctx.bind(WORK_CONTEXT_BINDING, getWorkContextHelper().getWorkContextMap());
  }

  public static void unbind(Context ctx) throws NamingException {
    ctx.unbind(WORK_CONTEXT_BINDING);
  }
}

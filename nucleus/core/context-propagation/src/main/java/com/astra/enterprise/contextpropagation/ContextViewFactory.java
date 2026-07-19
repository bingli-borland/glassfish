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

import java.util.EnumSet;

/**
 * Use this factory to provide support for a custom ViewCapable class.
 * The createInstance method is invoked through the a ContextMap's
 * createViewCapable method and as needed when decoding incoming propagation
 * contexts.
 */
public interface ContextViewFactory {
  public ViewCapable createInstance(View view);
  public EnumSet<PropagationMode> getPropagationModes();

}

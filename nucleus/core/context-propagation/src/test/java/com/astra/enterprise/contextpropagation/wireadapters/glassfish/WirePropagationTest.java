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


package com.astra.enterprise.contextpropagation.wireadapters.glassfish;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import com.astra.enterprise.contextpropagation.InsufficientCredentialException;
import com.astra.enterprise.contextpropagation.PropagationMode;
//import com.astra.enterprise.contextpropagation.adaptors.BootstrapUtils;
//import com.astra.enterprise.contextpropagation.adaptors.MockLoggerAdapter;
import com.astra.enterprise.contextpropagation.internal.Utils;
import com.astra.enterprise.contextpropagation.spi.ContextMapHelper;
import com.astra.enterprise.contextpropagation.spi.ContextMapPropagator;
import com.astra.enterprise.contextpropagation.wireadapters.glassfish.DefaultWireAdapter;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;

@Ignore
public class WirePropagationTest {
  
//  @BeforeClass
//  public static void setup() throws InsufficientCredentialException {
//    BootstrapUtils.bootstrap(new DefaultWireAdapter());
//    BootstrapUtils.populateMap();
//  }
//
//  @Test
//  public void testPropagateOverWire() throws IOException {
//    ContextMapPropagator wcPropagator = ContextMapHelper.getScopeAwarePropagator();
//    ByteArrayOutputStream baos = new ByteArrayOutputStream();
//    wcPropagator.sendRequest(baos, PropagationMode.SOAP);
//    MockLoggerAdapter.debug(Utils.toString(baos.toByteArray()));
//  }
}

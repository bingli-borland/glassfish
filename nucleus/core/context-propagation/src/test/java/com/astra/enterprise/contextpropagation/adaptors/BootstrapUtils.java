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


package com.astra.enterprise.contextpropagation.adaptors;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashSet;

//import mockit.Deencapsulation;

import com.astra.enterprise.contextpropagation.ContextMap;
import com.astra.enterprise.contextpropagation.ContextViewFactory;
import com.astra.enterprise.contextpropagation.InsufficientCredentialException;
import com.astra.enterprise.contextpropagation.PropagationMode;
import com.astra.enterprise.contextpropagation.View;
import com.astra.enterprise.contextpropagation.ViewCapable;
import com.astra.enterprise.contextpropagation.bootstrap.ContextBootstrap;
import com.astra.enterprise.contextpropagation.internal.Utils.ContextMapAdditionalAccessors;
import com.astra.enterprise.contextpropagation.spi.ContextMapHelper;
import com.astra.enterprise.contextpropagation.wireadapters.WireAdapter;

public class BootstrapUtils {
  
  private static class MyViewCapable implements ViewCapable {
    View view;   
    public MyViewCapable(View aView) {
      view = aView;
      view.put(".value", "a value", PropagationMode.defaultSet());
    }
    public String getValue() {
      return view.get(".value");
    }
  }

  public static void populateMap() throws InsufficientCredentialException {
    ContextMap wcMap = ContextMapHelper.getScopeAwareContextMap();
    wcMap.put("true", true, PropagationMode.defaultSet()); 
    wcMap.put("string", "string", PropagationMode.defaultSet());
    wcMap.put("one", 1L, PropagationMode.defaultSet());
    ((ContextMapAdditionalAccessors) wcMap).putAscii("ascii", "ascii", PropagationMode.defaultSet());
    ((ContextMapAdditionalAccessors) wcMap).putSerializable("serializable", new HashSet<String>(Arrays.asList("foo")), PropagationMode.defaultSet());
    wcMap.put("byte", (byte) 'b', PropagationMode.defaultSet());
    
    // View Capable Stuff
    // 1 - Create the factory (assumes that you have already created a ViewCapable class
    ContextViewFactory viewCapableFactory = new ContextViewFactory() {
      @Override
      public ViewCapable createInstance(View view) {
        return new MyViewCapable(view);
      }
      @Override
      public EnumSet<PropagationMode> getPropagationModes() {
        return PropagationMode.defaultSet();
      }    
    };
    // 2 - Register the factory
    ContextMapHelper.registerContextFactoryForPrefixNamed(
        "view capable", viewCapableFactory);
    // 3 - Create the ViewCapable instance
    wcMap.createViewCapable("view capable");
    assertEquals("a value", ((MyViewCapable) wcMap.get("view capable")).getValue());
    
    wcMap.get("ascii");
  }

//  public static void bootstrap(WireAdapter wireAdapter) {
//    reset();
//    /*ThreadLocalAccessor tla = Deencapsulation.getField(ContextBootstrap.class, "threadLocalAccessor");
//    tla.set(null);*/
//    ContextBootstrap.configure(new MockLoggerAdapter(), 
//        wireAdapter, new MockThreadLocalAccessor(), 
//        new MockContextAccessController(), "guid");   
//  }

//  public static void reset() {
//    Deencapsulation.setField(ContextBootstrap.class, "isConfigured", false);
//    try {
//      ContextMapHelper.getScopeAwareContextMap().get("true");
//      fail("Should get IllegalStateException");
//    } catch (InsufficientCredentialException e) {
//      fail(e.toString());
//    } catch (IllegalStateException ignoreThisIsExpected) {}
//  }




}

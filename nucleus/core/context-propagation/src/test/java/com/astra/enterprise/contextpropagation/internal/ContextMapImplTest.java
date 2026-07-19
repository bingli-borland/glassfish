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


package com.astra.enterprise.contextpropagation.internal;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.EnumSet;
import java.util.Iterator;

//import mockit.Deencapsulation;

import com.astra.enterprise.contextpropagation.ContextMap;
import com.astra.enterprise.contextpropagation.ContextViewFactory;
import com.astra.enterprise.contextpropagation.InsufficientCredentialException;
import com.astra.enterprise.contextpropagation.Location;
import com.astra.enterprise.contextpropagation.PropagationMode;
import com.astra.enterprise.contextpropagation.View;
import com.astra.enterprise.contextpropagation.ViewCapable;
//import com.astra.enterprise.contextpropagation.adaptors.BootstrapUtils;
//import com.astra.enterprise.contextpropagation.adaptors.MockLoggerAdapter;
import com.astra.enterprise.contextpropagation.internal.Entry.ContextType;
import com.astra.enterprise.contextpropagation.internal.Utils.AccessControlledMapFinder;
import com.astra.enterprise.contextpropagation.spi.ContextMapHelper;
import com.astra.enterprise.contextpropagation.wireadapters.glassfish.DefaultWireAdapter;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;

@Ignore
public class ContextMapImplTest {
//  private static Entry DUMMY_ENTRY;
//  private static EnumSet<PropagationMode> PROP_MODES = PropagationMode.defaultSet();
//  static ContextMap cm;
//  static AccessControlledMap acMap, savedMap; 
//  static AccessControlledMapFinder mapFinder = new AccessControlledMapFinder() {
//    @Override
//    protected AccessControlledMap getMapIfItExists() {
//      AccessControlledMap map = super.getMapIfItExists();
//      return map == null ? acMap : map;
//    }    
//  };
//  
//  @BeforeClass
//  public static void setupClass() {
//    BootstrapUtils.bootstrap(new DefaultWireAdapter());
//    DUMMY_ENTRY = 
//        new Entry("dummy", PropagationMode.defaultSet(), ContextType.STRING).init(true, true);
//    savedMap = new AccessControlledMap();
//    Deencapsulation.setField(Utils.class, "mapFinder", mapFinder);
//    cm = Utils.getScopeAwareContextMap();
//    savedMap.simpleMap.put("key", DUMMY_ENTRY);
//    savedMap.simpleMap.put("removeMe", DUMMY_ENTRY);
//    savedMap.simpleMap.put(Location.KEY, 
//        new Entry(new Location(new ViewImpl(Location.KEY)){}, 
//            PropagationMode.defaultSet(), 
//            ContextType.VIEW_CAPABLE).init(true, true));
//  }
//  
//  @Before
//  public void setup() {
//    BootstrapUtils.bootstrap(new DefaultWireAdapter());
//  }
//
//  @Test
//  public void testGet() throws InsufficientCredentialException {
//    acMap = null;   
//    assertNull(cm.get("key"));
//    acMap = savedMap;
//    assertEquals("dummy", cm.get("key"));
//  }
//
//  @Test
//  public void testPutString() throws InsufficientCredentialException {
//    checkPut("a String", "string", "new string", "put");
//  }
//
//  protected void checkPut(String key, Object origContext, Object newContext, String methodName) throws InsufficientCredentialException {
//    acMap = null;
//    Deencapsulation.invoke(cm, "put", key, origContext, PROP_MODES);
//    assertNotNull(mapFinder.getMapIfItExists());
//    assertEquals(origContext, mapFinder.getMapIfItExists().get(key));
//    assertTrue(PROP_MODES == mapFinder.getMapIfItExists().getPropagationModes(key));
//    assertEquals(origContext, Deencapsulation.invoke(cm, methodName, key, newContext, PROP_MODES));
//  }
//
//  @Test
//  public void testPutAscii() throws InsufficientCredentialException {
//    checkPut("an ascii String", "ascii string", "new string", "putAscii");
//  }
//
//  @Test
//  public void testPutNumber() throws InsufficientCredentialException {
//    checkPut("a long", 1L, 2L, "put");
//  }
//
//  @Test
//  public void testPutBoolean() throws InsufficientCredentialException {
//    checkPut("a boolean", true, false, "put");
//  }
//
//  @Test
//  public void testCreateViewCapable() throws InsufficientCredentialException {
//    acMap = savedMap;
//    String prefix = "a view capable";
//    ContextMapHelper.registerContextFactoryForPrefixNamed(prefix, 
//        new ContextViewFactory() {
//          @Override
//          public EnumSet<PropagationMode> getPropagationModes() {
//             return PropagationMode.defaultSet();
//          }
//          @Override
//          public ViewCapable createInstance(View view) {
//            return new ViewCapable() { /* dummy instance */};
//          }
//        });
//    assertNotNull(cm.createViewCapable(prefix));
//  }
//
//  @Test
//  public void testPutSerializable() throws InsufficientCredentialException {
//    checkPut("a Serializable", "serializable", "new serializable", "putSerializable");
//  }
//
//  @Test
//  public void testGetPropagationModes() throws InsufficientCredentialException {
//    acMap = null;   
//    assertNull(cm.getPropagationModes("key"));
//    acMap = savedMap;
//    assertEquals(PropagationMode.defaultSet(), cm.getPropagationModes("key"));
//  }
//
//  @Test
//  public void testRemove() throws InsufficientCredentialException {
//    acMap = savedMap;
//    assertNull(cm.remove("nonexistent"));
//    assertNotNull(cm.remove("removeMe"));
//  }
//
//  @Test
//  public void testPutCharacter() throws InsufficientCredentialException {
//    checkPut("a Character", 'c', 'd', "put");
//  }
//
//  @Ignore@Test(expected=AssertionError.class) // TODO re-evaluate this test
//  public void testGetLocationBeforeItIsSet1() {
//    acMap = null;
//    cm.getLocation();
//  }
//  
//  @Ignore@Test(expected=AssertionError.class) // TODO re-evaluate this test
//  public void testGetLocationBeforeItIsSet2() {
//    acMap = new AccessControlledMap();
//    cm.getLocation();
//  }
//  
//  @Test
//  public void testGetLocationNormalCase() {
//    acMap = savedMap;
//    Location location = cm.getLocation();
//    assertNotNull(location);
//  }
//
//  @Test
//  public void testIsEmpty() {
//    acMap = null;
//    assertTrue(cm.isEmpty());
//    acMap = new AccessControlledMap();
//    assertTrue(cm.isEmpty());
//    acMap = savedMap;
//    assertFalse(cm.isEmpty());    
//  }
//
//  @Test
//  public void testNames() {
//    acMap = null;
//    Iterator<?> iter = cm.names();
//    assertNull(iter);
//    acMap = savedMap;
//    iter = cm.names();
//    while (iter.hasNext()) {
//      MockLoggerAdapter.debug((String) iter.next());
//    }
//  }

}

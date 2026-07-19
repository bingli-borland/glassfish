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


package com.astra.enterprise.diagnostics.context.impl;

import mockit.Mock;
import mockit.MockUp;
import mockit.Mocked;
import mockit.Verifications;
import mockit.Expectations;
import mockit.integration.junit4.JMockit;

import com.astra.enterprise.contextpropagation.Location;
import com.astra.enterprise.contextpropagation.PropagationMode;
import com.astra.enterprise.contextpropagation.View;

import org.junit.Test;
import org.junit.Assert;
import org.junit.runner.RunWith;
import org.junit.Ignore;

import java.util.EnumSet;

@RunWith(JMockit.class)
public class ContextImplUnitTest {

 /**
  * Test that the Location field of ContextImpl uses the Location
  * object used at construction and that the Location returned from the
  * ContextImpl does not then change over the lifetime of the ContextImpl.
  */
  @Test
  @Ignore
  public void testConstructorsLocation(
    @Mocked final Location mockedLocation,
    @Mocked final View mockedView)
  {

    final String mockedLocationIdReturnValue = "mockedLocationIdReturnValue";
    final String mockedOriginReturnValue = "mockedOriginReturnValue";

    new MockUp<Location>()
    {
      @Mock
      public String getLocationId() { return mockedLocationIdReturnValue; }

      @Mock
      public String getOrigin() { return mockedOriginReturnValue; }
    };

    ContextImpl contextImpl = new ContextImpl(mockedView, mockedLocation);

    Location location1 = contextImpl.getLocation();
    Assert.assertSame("Location from contextImpl.getLocation() should be the instance passed in on construction.", mockedLocation, location1);

    // On the face of is these next two assertions seem perfectly reasonable
    // but in reality they prove nothing regarding the behaviour of the
    // com.astra.enterprise.diagnostics.context.impl code, but rather
    // verify that the  mocking framework is doing it's job: the getLocationId
    // and getOrigin methods are overridden by the mock framework to
    // return the values above, they are not returning state from the
    // mockedLocation object itself.
    /*
       Assert.assertEquals("LocationId from contextImpl.getLocation() should be the locationId value from the location used when constructing the ContextImpl.", location1.getLocationId(), mockedLocationIdReturnValue);
       Assert.assertEquals("Origin from contextImpl.getOrigin() should be the origin value from the location used when constructing the ContextImpl.", location1.getOrigin(), mockedOriginReturnValue);
    */

    Location location2 = contextImpl.getLocation();
    Assert.assertSame("Location from contextImpl.getLocation() should still be the instance passed in on construction.", mockedLocation, location2);
  }

 /**
  * Test that the put operations on an instance of ContextImpl delegate
  * as expected to the View object used in construction.
  */
  @Test
  @Ignore
  public void testDelegationOfPut(
    @Mocked final Location mockedLocation,
    @Mocked final View mockedView){

    ContextImpl contextImpl = new ContextImpl(mockedView, mockedLocation);

    contextImpl.put("KeyForString-Value1-true", "Value1", true);
    contextImpl.put("KeyForString-Value2-false", "Value2", false);

    contextImpl.put("KeyForNumber-5-true", 5, true);
    contextImpl.put("KeyForNumber-7-false", 7, false);

    new Verifications(){{
      mockedView.put("KeyForString-Value1-true", "Value1", EnumSet.of(
                                                  PropagationMode.THREAD,
                                                  PropagationMode.RMI,
                                                  PropagationMode.JMS_QUEUE,
                                                  PropagationMode.SOAP,
                                                  PropagationMode.MIME_HEADER,
                                                  PropagationMode.ONEWAY));
      mockedView.put("KeyForString-Value2-false", "Value2", EnumSet.of(
                                                  PropagationMode.LOCAL));

      mockedView.put("KeyForNumber-5-true", 5, EnumSet.of(
                                                  PropagationMode.THREAD,
                                                  PropagationMode.RMI,
                                                  PropagationMode.JMS_QUEUE,
                                                  PropagationMode.SOAP,
                                                  PropagationMode.MIME_HEADER,
                                                  PropagationMode.ONEWAY));
      mockedView.put("KeyForNumber-7-false", 7, EnumSet.of(
                                                  PropagationMode.LOCAL));
    }};

  }

 /**
  * Test that the get operation on an instance of ContextImpl delegates
  * as expected to the View object used in construction.
  */
  @Test
  @Ignore
  public void testDelegationOfGet(
    @Mocked final Location mockedLocation,
    @Mocked final View mockedView){

    final String key = "testDelegationOfGet-Key1";
    final String expectedValueOfKey1 = "testDelegationOfGet-Value1";
    ContextImpl contextImpl = new ContextImpl(mockedView, mockedLocation);

    new Expectations(){

      // We expect get to be called on the view, and we'll
      // instruct the mocking framework to return expectedValueOfKey1
      // so that we can also verify that contextImpl returns it.
      View expectationsRefViewVariable = mockedView;
      {
        expectationsRefViewVariable.get(key); returns(expectedValueOfKey1,null,null);
      }
    };

    String value = contextImpl.get(key);

    Assert.assertEquals("Value returned from contextImpl.get(\""+key+"\") is not the value expected.", expectedValueOfKey1, value);
  }

}

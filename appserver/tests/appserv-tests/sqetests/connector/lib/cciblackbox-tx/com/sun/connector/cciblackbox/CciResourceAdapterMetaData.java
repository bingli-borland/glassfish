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


package com.sun.connector.cciblackbox;

import javax.resource.cci.ResourceAdapterMetaData;

/**
 * this implementation class provides info about the capabilities of a 
 * resource adapter implementation.
 * @author Sheetal Vartak
 */
public class CciResourceAdapterMetaData implements ResourceAdapterMetaData {

  private String vendorName = "Oracle";

  private String adapterVersion = "1.0";

  private String specVersion = "1.0";

  private String adapterName = "CCI Resource Adapter";

  private String description = "Resource Adapter for CCI";

  public CciResourceAdapterMetaData() {
  }

  public String getAdapterVersion() {
    return adapterVersion;
  }

  public String getSpecVersion() {
    return specVersion;
  }

  public String getAdapterName() {
    return adapterName;
  }

  public String getAdapterVendorName() {
    return vendorName;
  }

  public String getAdapterShortDescription() {
    return description;
  }

  public void setAdapterVersion(String version) {
    this.adapterVersion = version;
  }

  public void setSpecVersion(String version) {
    this.specVersion = version;
  }

  public void setAdapterName(String name) {
    this.adapterName = name;
  }

  public void setAdapterVendorName(String name) {
    this.vendorName = name;
  }

  public void setAdapterShortDescription(String description) {
    this.description = description;
  }

  public String[] getInteractionSpecsSupported() {
    String[] str = new String[1];
    str[0] = new String("com.sun.connector.cciblackbox.CciInteractionSpec");
    return str;

  }

  public boolean supportsExecuteWithInputAndOutputRecord() {

    /* Method method;
      Class interactionClass = 
    Class.forName("javax.resource.cci.Interaction");
    try {
          method = 
      interactionClass.getDeclaredMethod(InteractionSpec,Record,Record);
    }catch(NoSuchMethodException e) { 
    return false;
    }
    if(method != null) {
    return true;
    }*/

    return true;

  }

  public boolean supportsExecuteWithInputRecordOnly() {
    /*  Method method;
      Class interactionClass = 
    Class.forName("javax.resource.cci.Interaction");
    try {
          method =
      interactionClass.getDeclaredMethod(InteractionSpec,Record);
    }catch(NoSuchMethodException e) { 
    return false;
    }
    if(method != null) {
    return true;
    }*/

    return true;
  }

  public boolean supportsLocalTransactionDemarcation() {

    return true;

  }
}

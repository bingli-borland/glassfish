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

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

import javax.resource.cci.InteractionSpec;

/**
 * This implementation class holds properties for driving an Interaction
 * with an EIS instance. This class is a Java Bean, hence it supports
 * bound properties.
 * @author Sheetal Vartak
 */
public class CciInteractionSpec implements InteractionSpec, java.io.Serializable {

  private String functionName;

  private String schema;

  private String catalog;

  private PropertyChangeSupport changes = new PropertyChangeSupport(this);

  public CciInteractionSpec() {
  }

  public String getFunctionName() {
    return this.functionName;
  }

  public void setFunctionName(String functionName) {
    String oldName = this.functionName;
    this.functionName = functionName;
    changes.firePropertyChange("functionName", oldName, functionName);
  }

  public String getCatalog() {
    return this.catalog;
  }

  public void setCatalog(String catalog) {
    String oldCatalog = this.catalog;
    this.catalog = catalog;
    changes.firePropertyChange("catalog", oldCatalog, catalog);
  }

  public String getSchema() {
    return this.schema;
  }

  public void setSchema(String schema) {
    String oldSchema = this.schema;
    this.schema = schema;
    changes.firePropertyChange("schema", oldSchema, schema);
  }

  public void addPropertyChangeListener(PropertyChangeListener l) {
    changes.addPropertyChangeListener(l);
  }

  public void removePropertyChangeListener(PropertyChangeListener l) {
    changes.removePropertyChangeListener(l);
  }

}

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

import java.sql.DatabaseMetaData;
import java.sql.Types;

/**
 * This class stores all the important properties of every parameter of a
 * stored procedure.
 * @author Sheetal Vartak
 */

public class Parameter {

  private String catalog;

  private String schema;

  private String procedureName;

  private String parameterName;

  private short parameterType;

  private short dataType;

  private short scale;

  //the above properties are the only important properties of the parameters

  public Parameter(String catalog, String schema, String procedureName, String parameterName,
      short parameterType, short dataType, short scale) {
    this.catalog = catalog;
    this.schema = schema;
    this.procedureName = procedureName;
    this.parameterName = parameterName;
    this.parameterType = parameterType;
    this.dataType = dataType;
    this.scale = scale;
  }

  public short getScale() {
    return scale;
  }

  public String getCatalog() {
    return catalog;
  }

  public void setCatalog(String catalog) {
    this.catalog = catalog;
  }

  public String getSchema() {
    return schema;
  }

  public void setSchema(String schema) {
    this.schema = schema;
  }

  public String getProcedureName() {
    return procedureName;
  }

  public void setProcedureName(String procedureName) {
    this.procedureName = procedureName;
  }

  public String getParameterName() {
    return parameterName;
  }

  public void setParameterName(String parameterName) {
    this.parameterName = parameterName;
  }

  public short getParameterType() {
    return parameterType;
  }

  public void setParameterType(short parameterType) {
    this.parameterType = parameterType;
  }

  public short getDataType() {
    return dataType;
  }

  public void setDataType(short dataType) {
    this.dataType = dataType;
  }

  public boolean isOutputColumn() {
    return (parameterType == DatabaseMetaData.procedureColumnOut || parameterType == DatabaseMetaData.procedureColumnInOut || parameterType == DatabaseMetaData.procedureColumnReturn);
  }

  public boolean isInputColumn() {
    return (parameterType == DatabaseMetaData.procedureColumnIn || parameterType == DatabaseMetaData.procedureColumnInOut);
  }

  public boolean isDecimalNumeric() {
    return (dataType == Types.NUMERIC || dataType == Types.DECIMAL);
  }
}

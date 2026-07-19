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


package com.astra.enterprise.contextpropagation.wireadapters;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.util.EnumSet;

import com.astra.enterprise.contextpropagation.PropagationMode;
import com.astra.enterprise.contextpropagation.bootstrap.ContextBootstrap;
import com.astra.enterprise.contextpropagation.bootstrap.LoggerAdapter.Level;
import com.astra.enterprise.contextpropagation.bootstrap.LoggerAdapter.MessageID;
import com.astra.enterprise.contextpropagation.internal.Entry;
import com.astra.enterprise.contextpropagation.internal.Entry.ContextType;

/**
 * This class provides a framework for collecting catalog information, writing
 * the catalog ahead of all other contexts and for skipping over the deserialization
 * of contexts that cannot be deserialized.
 */
public abstract class AbstractWireAdapter implements WireAdapter {
  protected static final int READ_LIMIT = 32000;
  protected String key;
  private OutputStream outputStream;
  private ByteArrayOutputStream bufferedStream;
  PositionAwareObjectOutputStream oos;
  protected ObjectInputStream ois;
  Catalog catalog = new Catalog();
  private boolean needsToReadCatalog = true;

  @Override
  public final void prepareToWriteTo(OutputStream out) throws IOException {
    outputStream = out;
    bufferedStream = new ByteArrayOutputStream();
    oos = new PositionAwareObjectOutputStream(bufferedStream); 
    writeHeader(oos);
    catalog.add(oos.position());
  }

  protected abstract void writeHeader(ObjectOutputStream os)  throws IOException;

  @Override
  public final <T> void write(String key, Entry entry) throws IOException {
    write(oos, key, entry.getValue(), entry.getContextType(), entry.getPropagationModes(), 
        entry.getContextType() == ContextType.OPAQUE ? entry.getClassName() : null);
    catalog.add(oos.position());
    ContextBootstrap.debug(MessageID.WRITE_ENTRY, catalog.positions.size(), key, entry);
  }

  protected abstract void write(ObjectOutputStream oos, String key, Object value, ContextType contextType, 
      EnumSet<PropagationMode> propagationModes, String className) throws IOException;

  @Override
  public final void prepareToReadFrom(InputStream is) throws IOException {
    catalog.prepareToRead();
    ois = new ResettableObjectInputStream(is);
    readHeader(ois, catalog);  
  }

  protected abstract void readHeader(ObjectInputStream ois, Catalog catalog) throws IOException;

  @Override
  public final void flush() throws IOException {
    write(oos, catalog);
    writeFooter(oos);
    oos.flush();
    byte[] contents = bufferedStream.toByteArray();
    catalog.updateCatalogMetadata(contents);
    outputStream.write(contents); 
  }

  protected abstract void write(ObjectOutputStream objectOutputStream, Catalog catalog) throws IOException;

  protected abstract void writeFooter(ObjectOutputStream objectOutputStream) throws IOException;
  
  @Override
  public final String readKey() throws IOException {
    try {
      catalog.upItemNumber(1);
      key = nextKey();
      if (key == null) {
        read(false, ois, catalog);
      }
    } catch (IOException ioe) {
      ContextBootstrap.getLoggerAdapter().log(Level.ERROR, ioe,
          MessageID.ERROR_IOEXCEPTION_WHILE_READING_KEY, key);
      if (catalog.skipToNextItem(ois)) {
        key = readKey();
      } else {
        return null;
      }
    }
    ContextBootstrap.debug(MessageID.READ_KEY, key);
    return key;
  }

  protected abstract void read(boolean mandatory, ObjectInputStream ois, Catalog catalog) throws IOException;

  protected abstract String nextKey() throws IOException;

  @Override
  public final Entry readEntry() throws IOException, ClassNotFoundException {
    try {
      return nextEntry();
    } catch (ClassNotFoundException cnfe) {
      ContextBootstrap.getLoggerAdapter().log(Level.ERROR, cnfe,
          MessageID.ERROR_CLASSNOTFOUND, key);
      recover(ois, catalog);
      return null;
    } catch (IOException ioe) {
      ContextBootstrap.getLoggerAdapter().log(Level.ERROR, ioe,
          MessageID.ERROR_IOEXCEPTION_WHILE_READING_ENTRY, key);
      recover(ois, catalog);
      return null;
    }
  }
  
  private void recover(ObjectInputStream ois, Catalog catalog) throws IOException, ClassNotFoundException {
    if (needsToReadCatalog ) {
      read(true, ois, catalog);
      needsToReadCatalog = false;
    }
    catalog.skipToNextItem(ois);
  }

  protected abstract Entry nextEntry() throws ClassNotFoundException, IOException;
}

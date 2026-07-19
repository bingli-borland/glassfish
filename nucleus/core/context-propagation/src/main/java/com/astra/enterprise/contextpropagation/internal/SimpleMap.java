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

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import com.astra.enterprise.contextpropagation.ContextLifecycle;
import com.astra.enterprise.contextpropagation.PropagationMode;
import com.astra.enterprise.contextpropagation.bootstrap.ContextBootstrap;
import com.astra.enterprise.contextpropagation.bootstrap.LoggerAdapter;
import com.astra.enterprise.contextpropagation.bootstrap.LoggerAdapter.Level;
import com.astra.enterprise.contextpropagation.bootstrap.LoggerAdapter.MessageID;
import com.astra.enterprise.contextpropagation.internal.Entry.ContextType;

/*
 * This map is used by the AccessControlleMap, which is itself used by ContextMap.
 * It has full access to the ContextMap data. It takes care of the
 * following tasks:
 *  - validating the data
 *  - notifying LifecycleListeners of the following events: context
 *    added*, changed or removed.
 *  * records the object to notify so that the ContextMapPropagator may send 
 *    the notifications after we are done reading all the contexts.
 */
public class SimpleMap { 
  private final LoggerAdapter logger = ContextBootstrap.getLoggerAdapter();
  HashMap<String, Entry> map = new HashMap<String, Entry>();
  private List<ContextLifecycle> addedContexts;

  Entry getEntry(String key) {
    validate("get", key);
    Entry entry = map.get(key);
    if (logger.isLoggable(Level.DEBUG)) {
      logger.log(Level.DEBUG, MessageID.OPERATION, "getEntry", key, entry);
    }
    return entry;
  }

  protected void prepareToPropagate() {
    addedContexts = new LinkedList<ContextLifecycle>();
  }

  protected List<ContextLifecycle> getAddedContextLifecycles() { 
    List<ContextLifecycle> result = addedContexts;
    addedContexts = null;
    return result;
  }

  @SuppressWarnings("unchecked")
  public <T> T get(String key) {
    return (T) extractResult(key, getEntry(key), "get");
  }

  @SuppressWarnings("unchecked")
  private <T> T extractResult(String key, Entry entry, String operation) {
    T result =  (T) (entry == null ? null : entry.value); 
    if (logger.isLoggable(Level.DEBUG)) {
      logger.log(Level.DEBUG, MessageID.OPERATION, operation, key, result);
    }
    return result;
  }

  @SuppressWarnings("unchecked")
  public <T> T put(String key, Entry entry) {
    validate(key, entry);
    T value = (T) entry.getValue();
    Entry oldEntry = map.put(key, entry);
    if (oldEntry != null && (oldEntry.getValue() instanceof ContextLifecycle)) {
      ((ContextLifecycle) oldEntry.value).contextChanged(value);
    } 
    if (entry.getValue() instanceof ContextLifecycle) {
      ContextLifecycle ctx = (ContextLifecycle) entry.getValue();
      if (addedContexts == null) {
        ctx.contextAdded();
      } else {
        addedContexts.add(ctx);
      }
    }    
    if (logger.isLoggable(Level.DEBUG)) {
      logger.log(Level.DEBUG, MessageID.PUT, key, value, oldEntry == null ? null : oldEntry.value);
    }
    return (T) (oldEntry == null ? null : oldEntry.value);
  }

  @SuppressWarnings("unchecked")
  public <T> T remove(String key) {
    validate("remove", key);
    Entry entry = (Entry) map.remove(key);
    if (entry != null) {
      if (entry.getValue() instanceof ContextLifecycle) {
        ((ContextLifecycle) entry.getValue()).contextRemoved();
      }
      if (entry.contextType == ContextType.VIEW_CAPABLE) {
        ((ViewImpl) entry.getView()).clean();
      }
    }
    return (T) extractResult(key, entry, "remove");
  }

  private void validate(String key, Entry entry) {
    if (key == null || key.isEmpty()) {
      throw new IllegalArgumentException("Cannot use null key");
    }
    if (entry == null) {
      throw new IllegalArgumentException("Cannot use null entry");
    }
    if (entry.value == null) {
      throw new IllegalArgumentException("Cannot use null value");
    }
    entry.validate();
  }

  private void validate(String operation, String key) {
    if (key == null || key.isEmpty()) {
      throw new IllegalArgumentException("Cannot use null key");
    }
  }

  public Iterator<Map.Entry<String, Entry>> iterator(final Filter filter, final PropagationMode mode) {
    return new Iterator<Map.Entry<String, Entry>>() {
      Iterator<Map.Entry<String, Entry>> it = map.entrySet().iterator(); 
      Map.Entry<String, Entry> next;
      Map.Entry<String, Entry> last;

      @Override
      public boolean hasNext() {
        return next == null ? findNext() : true;
      }

      @Override
      public Map.Entry<String, Entry> next() {
        if (next == null && !findNext()) {
          throw new NoSuchElementException(); 
        } else {
          last = next;
          next = null;
          return last;
        }
      }

      private boolean findNext() {
        while (it.hasNext()) {
          Map.Entry<String, Entry> entry = it.next();
          if (filter.keep(entry, mode)) {
            next = entry;
            return true;
          }
        }
        next = null;
        return false;
      }

      @Override
      public void remove() {
        if (last == null) throw new IllegalStateException("Make sure that next is called before calling remove, or that there are elements to remove");
        it.remove();
        if (logger.isLoggable(Level.DEBUG)) {
          logger.log(Level.DEBUG, MessageID.OPERATION, "remove", last.getKey(), last.getValue().value);
        }
        last = null;
      }

    };
  }

  public interface Filter {
    boolean keep(Map.Entry<String, Entry> mapEntry, PropagationMode mode);
  }

}

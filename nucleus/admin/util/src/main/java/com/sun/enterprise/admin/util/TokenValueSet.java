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


package com.sun.enterprise.admin.util;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/** Represents the Set of TokenValue objects.
 *
 * @author  kedar
 */

public class TokenValueSet implements Cloneable {
    
    private final Set<TokenValue> values;
    
    public TokenValueSet() {
        values = new HashSet<TokenValue>();
    }
    
    public TokenValueSet(final Set<TokenValue> values) {
        //if (!isTokenValueSet(values)) {
          //  throw new IllegalArgumentException("Invalid set");
        //}
        this.values = new HashSet<TokenValue>();
        this.values.addAll(values);
    }
    
    public void add(final TokenValue tokenValue) {
        this.values.add(tokenValue);
    }
    
    public void addAll(final Set<TokenValue> more) {
        this.values.addAll(more);
    }
    
    public void remove(final TokenValue tokenValue) {
        this.values.remove(tokenValue);
    }
    
    public void clear() {
        this.values.clear();
    }
    
    public Iterator<TokenValue> iterator() {
        return ( this.values.iterator() );
    }
    
    public boolean isEmpty() {
        return ( this.values.isEmpty() );
    }
    
    public Object[] toArray() {
        return ( this.values.toArray() );
    }
    
    public int size() {
        return ( this.values.size() );
    }
    
    @Override
    public Object clone() throws CloneNotSupportedException {
        return ( super.clone() );
    }
    
    @Override
    public String toString() {
        StringBuilder buf = new StringBuilder();
        Iterator<TokenValue> iter = this.iterator();
        while(iter.hasNext()) {
            TokenValue tv = iter.next();
            buf.append(tv.toString());
            buf.append(System.getProperty("line.separator"));
        }
        return buf.toString();
    }
}

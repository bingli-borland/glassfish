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


package com.astra.enterprise.resources.custom.factory;


import javax.naming.spi.ObjectFactory;
import javax.naming.Name;
import javax.naming.Context;
import javax.naming.Reference;
import javax.naming.RefAddr;
import java.io.Serializable;
import java.util.Hashtable;
import java.util.Enumeration;
import java.util.Locale;

public class PrimitivesAndStringFactory implements Serializable, ObjectFactory {

    public Object getObjectInstance(Object obj, Name name, Context nameCtx, Hashtable<?, ?> environment) throws Exception {
        Reference ref = (Reference)obj;

        Enumeration<RefAddr> refAddrs = ref.getAll();
        String type = null;
        String value = null;
        while(refAddrs.hasMoreElements()){
            RefAddr addr = refAddrs.nextElement();
            String propName = addr.getType();

            type = ref.getClassName();

            if(propName.equalsIgnoreCase("value")){
                value = (String)addr.getContent();
            }
        }

        if(type != null && value != null){
            type = type.toUpperCase(Locale.getDefault());
            if(type.endsWith("INT") || type.endsWith("INTEGER")){
                return Integer.valueOf(value);
            } else if (type.endsWith("LONG")){
                return Long.valueOf(value);
            } else if(type.endsWith("DOUBLE")){
                return Double.valueOf(value);
            } else if(type.endsWith("FLOAT") ){
                return Float.valueOf(value);
            } else if(type.endsWith("CHAR") || type.endsWith("CHARACTER")){
                return value.charAt(0);
            } else if(type.endsWith("SHORT")){
                return Short.valueOf(value);
            } else if(type.endsWith("BYTE")){
                return Byte.valueOf(value);
            } else if(type.endsWith("BOOLEAN")){
                return Boolean.valueOf(value);
            } else if(type.endsWith("STRING")){
                return value;
            }else{
                throw new IllegalArgumentException("unknown type ["+type+"] ");
            }
        }else if (type == null){
            throw new IllegalArgumentException("type cannot be null");
        }else{
            throw new IllegalAccessException("value cannot be null");
        }
    }
}
